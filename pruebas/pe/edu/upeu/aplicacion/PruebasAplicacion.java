package pe.edu.upeu.aplicacion;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.List;
import pe.edu.upeu.models.cliente;
import pe.edu.upeu.models.persona;
import pe.edu.upeu.models.tipoDocumento;
import pe.edu.upeu.models.trabajador;

public final class PruebasAplicacion {
    public static void main(String[] args) throws IOException {
        protegerIntegridadDelRegistro();
        validarTrabajadores();
        completarCrudDeClientes();
        completarCrudDeTrabajadores();
        terminarConEntradaInterrumpida();
        System.out.println("5 escenarios de prueba superados.");
    }

    private static void protegerIntegridadDelRegistro() {
        Registro<cliente> registro = Registro.clientes();
        cliente ana = cliente(7, "  Ana  ");
        comprobar(registro.agregar(ana), "alta del cliente");
        comprobar(registro.agregar(cliente(2, "Luis")), "alta de un segundo cliente");
        comprobar(!registro.agregar(cliente(7, "Duplicado")), "rechazo de un ID duplicado");
        rechazar(() -> registro.agregar(cliente(0, "Ana")), "rechazo de un ID cero");
        rechazar(() -> registro.agregar(cliente(8, " \t")), "rechazo de un nombre vacío");
        cliente sinDocumento = cliente(8, "Ana");
        sinDocumento.settDocumento(null);
        rechazar(() -> registro.agregar(sinDocumento), "rechazo de un tipo de documento ausente");
        comprobar(!registro.existe(8), "las altas inválidas no guardan datos");

        ana.setIdpersona(34);
        ana.setNombre("Mutado fuera del registro");
        ana.gettDocumento().setDescripción("Pasaporte");
        cliente copia = registro.buscar(7).orElseThrow();
        comprobar(copia.getNombre().equals("Ana"), "normalización y copia al guardar");
        comprobar(copia.gettDocumento().getDescripción().equals("DNI"), "copia del documento anidado");
        copia.setNumeroDocumento("modificado");
        copia.gettDocumento().setDescripción("Otro");
        List<cliente> listado = registro.listar();
        comprobar(listado.stream().map(persona::getIdpersona).toList().equals(List.of(7, 2)),
                "orden de registro estable");
        listado.getFirst().setNombre("modificado");
        cliente intacto = registro.buscar(7).orElseThrow();
        comprobar(intacto.getNombre().equals("Ana") && intacto.getNumeroDocumento().equals("00123456")
                && intacto.gettDocumento().getDescripción().equals("DNI"), "copia al consultar y listar");

        rechazar(() -> registro.editar(7, cliente(2, "Cambio de ID")), "edición con un ID distinto");
        rechazar(() -> registro.editar(7, cliente(7, "")), "edición con datos inválidos");
        comprobar(registro.buscar(7).orElseThrow().getNombre().equals("Ana"),
                "una edición inválida conserva el registro original");
        comprobar(!registro.editar(99, cliente(99, "Ausente")), "editar un ID inexistente");
        comprobar(registro.editar(7, cliente(7, "Elsa")), "edición de un cliente registrado");
        comprobar(registro.buscar(7).orElseThrow().getNombre().equals("Elsa"), "edición aplicada al ID original");
        comprobar(registro.listar().getFirst().getIdpersona() == 7, "editar conserva el orden");
        comprobar(registro.eliminar(7) && !registro.eliminar(7), "eliminación y eliminación repetida");
        comprobar(Registro.clientes().listar().isEmpty(), "registro independiente por instancia");
    }

    private static void validarTrabajadores() {
        Registro<trabajador> registro = Registro.trabajadores();
        for (double salario : new double[] {-1, Double.NaN, Double.POSITIVE_INFINITY}) {
            rechazar(() -> registro.agregar(trabajador(salario)), "rechazo de salario " + salario);
        }
        comprobar(registro.listar().isEmpty(), "salarios inválidos no crean trabajadores");
        comprobar(registro.agregar(trabajador(0)), "el salario cero es válido");
        rechazar(() -> registro.editar(7, trabajador(Double.NaN)), "rechazo de una edición con salario inválido");
        comprobar(registro.buscar(7).orElseThrow().getSalario() == 0, "salario anterior intacto");
    }

    private static void completarCrudDeClientes() throws IOException {
        String salida = ejecutar("""
                texto
                4
                1
                4
                1
                -7
                2147483648
                7

                 Zoé
                Ríos
                DNI
                00123456
                zoe@example.test
                Frecuente
                1
                7
                5
                7
                2
                7
                Zoé
                Rivera
                CE
                000012345
                contacto@example.test
                Nuevo
                4
                3
                7
                5
                7
                6
                3
                """);
        contieneEnOrden(salida, "Ingresa un entero entre 1 y 3.", "No hay registros.",
                "Ingresa un entero entre 1 y 2147483647.", "Este campo es obligatorio.",
                "Registro agregado. ID: 7", "Ya existe un registro con ID: 7", "Nombre: Zoé Ríos",
                "Documento: DNI 00123456", "Contacto: zoe@example.test", "Tipo de cliente: Frecuente",
                "Registro actualizado. ID: 7", "Nombre: Zoé Rivera", "Documento: CE 000012345",
                "Contacto: contacto@example.test", "Tipo de cliente: Nuevo", "Registro eliminado. ID: 7",
                "No existe un registro con ID: 7", "Hasta luego.");
    }

    private static void completarCrudDeTrabajadores() throws IOException {
        String salida = ejecutar("""
                1
                1
                7
                Ana
                Ríos
                DNI
                00123456
                ana@example.test
                Particular
                6
                2
                4
                1
                7
                Luis
                Muñoz
                DNI
                00345678
                NaN
                Infinity
                -10
                1,2.3
                0x1.0p1
                9007199254740993
                1200,50
                SIS
                Logística
                Asistente
                5
                7
                2
                99
                2
                7
                Luis
                Muñoz
                CE
                000876543
                1420.75
                EsSalud
                Operaciones
                Coordinador
                4
                3
                7
                4
                6
                1
                5
                7
                6
                3
                """);
        contieneEnOrden(salida, "Registro agregado. ID: 7", "No hay registros.",
                "Ingresa un salario decimal no negativo", "Registro agregado. ID: 7", "Salario: 1200.5",
                "Seguro: SIS", "Área de trabajo: Logística", "Cargo: Asistente", "No existe un registro con ID: 99",
                "Registro actualizado. ID: 7", "Documento: CE 000876543", "Salario: 1420.75", "Seguro: EsSalud",
                "Área de trabajo: Operaciones", "Cargo: Coordinador", "Registro eliminado. ID: 7",
                "No hay registros.", "Nombre: Ana Ríos", "Hasta luego.");
        comprobar(salida.split("Ingresa un salario decimal no negativo", -1).length == 7,
                "la consola rechazó las seis entradas de salario inválidas");
    }

    private static void terminarConEntradaInterrumpida() throws IOException {
        contieneEnOrden(ejecutar(""), "Fin de la entrada. Sesión terminada.");
        String salida = ejecutar("1\n1\n7\nAna\nRíos\nDNI\n00123456\ncontacto\nTipo\n2\n7\nSolo nombre");
        contieneEnOrden(salida, "Registro agregado. ID: 7", "Fin de la entrada. Sesión terminada.");
        comprobar(!salida.contains("Registro actualizado"), "una edición interrumpida no se confirma");
    }

    private static String ejecutar(String entrada) throws IOException {
        StringWriter salida = new StringWriter();
        new Aplicacion(new BufferedReader(new StringReader(entrada)), new PrintWriter(salida)).ejecutar();
        return salida.toString();
    }

    private static cliente cliente(int id, String nombre) {
        return new cliente("contacto", "Frecuente", id, nombre, "Ríos", new tipoDocumento("DNI"), "00123456");
    }

    private static trabajador trabajador(double salario) {
        return new trabajador(salario, "SIS", "Logística", "Auxiliar", 7, "Luis", "Ríos",
                new tipoDocumento("DNI"), "00345678");
    }

    private static void contieneEnOrden(String salida, String... fragmentos) {
        int posicion = 0;
        for (String fragmento : fragmentos) {
            int indice = salida.indexOf(fragmento, posicion);
            comprobar(indice != -1, "no se encontró en orden: «" + fragmento + "»\n" + salida);
            posicion = indice + fragmento.length();
        }
    }

    private static void rechazar(Runnable operacion, String caso) {
        try {
            operacion.run();
        } catch (IllegalArgumentException esperado) {
            return;
        }
        throw new AssertionError(caso);
    }

    private static void comprobar(boolean cumple, String caso) {
        if (!cumple) {
            throw new AssertionError(caso);
        }
    }
}
