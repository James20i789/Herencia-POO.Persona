package pe.edu.upeu.aplicacion;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.UnaryOperator;
import pe.edu.upeu.models.cliente;
import pe.edu.upeu.models.persona;
import pe.edu.upeu.models.tipoDocumento;
import pe.edu.upeu.models.trabajador;

final class Registro<T extends persona> {
    private final Map<Integer, T> personas = new LinkedHashMap<>();
    // Los modelos originales y su tipo de documento son mutables.
    private final UnaryOperator<T> copiar;

    private Registro(UnaryOperator<T> copiar) {
        this.copiar = copiar;
    }

    static Registro<cliente> clientes() {
        return new Registro<>(datos -> new cliente(
                requerido(datos.getInfoDeContacto(), "El contacto"),
                requerido(datos.getTipoCliente(), "El tipo de cliente"),
                datos.getIdpersona(), requerido(datos.getNombre(), "El nombre"),
                requerido(datos.getApellido(), "Los apellidos"), documento(datos),
                requerido(datos.getNumeroDocumento(), "El número de documento")));
    }

    static Registro<trabajador> trabajadores() {
        return new Registro<>(datos -> {
            double salario = datos.getSalario();
            if (!Double.isFinite(salario) || salario < 0) {
                throw new IllegalArgumentException("El salario debe ser un número finito no negativo.");
            }
            return new trabajador(salario,
                    requerido(datos.getSeguro(), "El seguro"),
                    requerido(datos.getAreaTrabajo(), "El área de trabajo"),
                    requerido(datos.getCargo(), "El cargo"),
                    datos.getIdpersona(), requerido(datos.getNombre(), "El nombre"),
                    requerido(datos.getApellido(), "Los apellidos"), documento(datos),
                    requerido(datos.getNumeroDocumento(), "El número de documento"));
        });
    }

    boolean agregar(T datos) {
        Objects.requireNonNull(datos, "Se requieren los datos de la persona.");
        int id = datos.getIdpersona();
        validarId(id);
        return personas.putIfAbsent(id, copiar.apply(datos)) == null;
    }

    boolean editar(int id, T datos) {
        validarId(id);
        Objects.requireNonNull(datos, "Se requieren los datos de la persona.");
        if (datos.getIdpersona() != id) {
            throw new IllegalArgumentException("El ID de un registro no se puede cambiar.");
        }
        return personas.replace(id, copiar.apply(datos)) != null;
    }

    boolean eliminar(int id) {
        validarId(id);
        return personas.remove(id) != null;
    }

    boolean existe(int id) {
        validarId(id);
        return personas.containsKey(id);
    }

    Optional<T> buscar(int id) {
        validarId(id);
        return Optional.ofNullable(personas.get(id)).map(copiar);
    }

    List<T> listar() {
        return personas.values().stream().map(copiar).toList();
    }

    private static void validarId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }
    }

    private static tipoDocumento documento(persona datos) {
        tipoDocumento tipo = datos.gettDocumento();
        return new tipoDocumento(requerido(tipo == null ? null : tipo.getDescripción(),
                "El tipo de documento"));
    }

    private static String requerido(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " es un campo obligatorio.");
        }
        return valor.strip();
    }
}
