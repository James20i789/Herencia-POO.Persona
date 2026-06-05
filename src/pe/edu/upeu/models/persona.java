/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.models;

/**
 *
 * @JK James Rios
 */
public class persona {

    private int idpersona;
    private String nombre;
    private String apellido;
    private tipoDocumento tDocumento;
    private String numeroDocumento;

    public persona() {
    }

    public persona(int idpersona, String nombre, String apellido, tipoDocumento tDocumento, String numeroDocumento) {
        this.idpersona = idpersona;
        this.nombre = nombre;
        this.apellido = apellido;
        this.tDocumento = tDocumento;
        this.numeroDocumento = numeroDocumento;
    }

    public int getIdpersona() {
        return idpersona;
    }

    public void setIdpersona(int idpersona) {
        this.idpersona = idpersona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public tipoDocumento gettDocumento() {
        return tDocumento;
    }

    public void settDocumento(tipoDocumento tDocumento) {
        this.tDocumento = tDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    // MÉTODO POLIMORFISMO
    public void mostrarInfo(persona p) {
        System.out.println(" \n====== |INFORMACIÓN PERSONAL| ======");

    }
}
