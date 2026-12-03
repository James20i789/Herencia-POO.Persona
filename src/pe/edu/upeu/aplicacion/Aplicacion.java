package pe.edu.upeu.aplicacion;

import java.io.BufferedReader;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;
import pe.edu.upeu.models.cliente;
import pe.edu.upeu.models.persona;
import pe.edu.upeu.models.tipoDocumento;
import pe.edu.upeu.models.trabajador;

public final class Aplicacion {
    private static final Pattern DECIMAL = Pattern.compile("[0-9]+([.,][0-9]+)?");

    private final BufferedReader entrada;
    private final PrintWriter salida;
    private final Registro<cliente> clientes = Registro.clientes();
    private final Registro<trabajador> trabajadores = Registro.trabajadores();

    Aplicacion(BufferedReader entrada, PrintWriter salida) {
        this.entrada = entrada;
        this.salida = salida;
    }

    public static void main(String[] args) {
        var entrada = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        var salida = new PrintWriter(System.out, true, StandardCharsets.UTF_8);
        try {
            new Aplicacion(entrada, salida).ejecutar();
        } catch (IOException error) {
            var errores = new PrintWriter(System.err, true, StandardCharsets.UTF_8);
            errores.println("Error al leer la entrada: " + error.getMessage());
            System.exit(1);
        }
    }

    void ejecutar() throws IOException {
        try {
            while (true) {
                salida.println("""
                        \nHerencia POO · Persona
                        1. Clientes
                        2. Trabajadores
                        3. Salir""");
                switch (entero("Opción", 1, 3)) {
                    case 1 -> menu("Clientes", clientes, this::leerCliente);
                    case 2 -> menu("Trabajadores", trabajadores, this::leerTrabajador);
                    case 3 -> {
                        salida.println("Hasta luego.");
                        return;
                    }
                }
            }
        } catch (EOFException fin) {
            salida.println("Fin de la entrada. Sesión terminada.");
        }
    }

    private <T extends persona> void menu(String titulo, Registro<T> registro, Lector<T> lector)
            throws IOException {
        while (true) {
            salida.println("\n" + titulo);
            salida.println("""
                    1. Agregar
                    2. Editar
                    3. Eliminar
                    4. Listar
                    5. Buscar por ID
                    6. Volver""");
            switch (entero("Opción", 1, 6)) {
                case 1 -> agregar(registro, lector);
                case 2 -> editar(registro, lector);
                case 3 -> {
                    int id = leerId();
                    if (registro.eliminar(id)) {
                        salida.println("Registro eliminado. ID: " + id);
                    } else {
                        noEncontrado(id);
                    }
                }
                case 4 -> listar(registro.listar());
                case 5 -> {
                    int id = leerId();
                    Optional<T> datos = registro.buscar(id);
                    datos.ifPresentOrElse(this::mostrar, () -> noEncontrado(id));
                }
                case 6 -> {
                    return;
                }
            }
        }
    }

    private <T extends persona> void agregar(Registro<T> registro, Lector<T> lector) throws IOException {
        int id = leerId();
        if (registro.existe(id)) {
            salida.println("Ya existe un registro con ID: " + id);
            return;
        }
        registro.agregar(lector.leer(id));
        salida.println("Registro agregado. ID: " + id);
    }

    private <T extends persona> void editar(Registro<T> registro, Lector<T> lector) throws IOException {
        int id = leerId();
        if (!registro.existe(id)) {
            noEncontrado(id);
            return;
        }
        registro.editar(id, lector.leer(id));
        salida.println("Registro actualizado. ID: " + id);
    }

    private void listar(List<? extends persona> personas) {
        if (personas.isEmpty()) {
            salida.println("No hay registros.");
            return;
        }
        personas.forEach(this::mostrar);
    }

    private void noEncontrado(int id) {
        salida.println("No existe un registro con ID: " + id);
    }

    private void mostrar(persona datos) {
        salida.println("ID: " + datos.getIdpersona());
        salida.println("Nombre: " + datos.getNombre() + " " + datos.getApellido());
        salida.println("Documento: " + datos.gettDocumento().getDescripción() + " "
                + datos.getNumeroDocumento());
        if (datos instanceof cliente cliente) {
            salida.println("Contacto: " + cliente.getInfoDeContacto());
            salida.println("Tipo de cliente: " + cliente.getTipoCliente());
        } else if (datos instanceof trabajador trabajador) {
            salida.println("Salario: " + BigDecimal.valueOf(trabajador.getSalario())
                    .stripTrailingZeros().toPlainString());
            salida.println("Seguro: " + trabajador.getSeguro());
            salida.println("Área de trabajo: " + trabajador.getAreaTrabajo());
            salida.println("Cargo: " + trabajador.getCargo());
        }
    }

    private cliente leerCliente(int id) throws IOException {
        cliente datos = leerPersona(new cliente(), id);
        datos.setInfoDeContacto(texto("Contacto"));
        datos.setTipoCliente(texto("Tipo de cliente"));
        return datos;
    }

    private trabajador leerTrabajador(int id) throws IOException {
        trabajador datos = leerPersona(new trabajador(), id);
        datos.setSalario(salario());
        datos.setSeguro(texto("Seguro"));
        datos.setAreaTrabajo(texto("Área de trabajo"));
        datos.setCargo(texto("Cargo"));
        return datos;
    }

    private <T extends persona> T leerPersona(T datos, int id) throws IOException {
        datos.setIdpersona(id);
        datos.setNombre(texto("Nombre"));
        datos.setApellido(texto("Apellidos"));
        datos.settDocumento(new tipoDocumento(texto("Tipo de documento")));
        datos.setNumeroDocumento(texto("Número de documento"));
        return datos;
    }

    private int leerId() throws IOException {
        return entero("ID", 1, Integer.MAX_VALUE);
    }

    private int entero(String mensaje, int minimo, int maximo) throws IOException {
        while (true) {
            try {
                int valor = Integer.parseInt(leerLinea(mensaje));
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
            } catch (NumberFormatException error) {
                // La próxima iteración permite corregir la entrada.
            }
            salida.printf("Ingresa un entero entre %d y %d.%n", minimo, maximo);
        }
    }

    private double salario() throws IOException {
        while (true) {
            String valor = leerLinea("Salario (decimal con punto o coma)");
            if (DECIMAL.matcher(valor).matches()) {
                BigDecimal decimal = new BigDecimal(valor.replace(',', '.'));
                double numero = decimal.doubleValue();
                if (Double.isFinite(numero) && decimal.compareTo(BigDecimal.valueOf(numero)) == 0) {
                    return numero;
                }
            }
            salida.println("Ingresa un salario decimal no negativo que pueda conservarse sin redondeo.");
        }
    }

    private String texto(String mensaje) throws IOException {
        while (true) {
            String valor = leerLinea(mensaje);
            if (!valor.isBlank()) {
                return valor;
            }
            salida.println("Este campo es obligatorio.");
        }
    }

    private String leerLinea(String mensaje) throws IOException {
        salida.print(mensaje + ": ");
        salida.flush();
        String linea = entrada.readLine();
        if (linea == null) {
            throw new EOFException();
        }
        return linea.strip();
    }

    @FunctionalInterface
    private interface Lector<T> {
        T leer(int id) throws IOException;
    }
}
