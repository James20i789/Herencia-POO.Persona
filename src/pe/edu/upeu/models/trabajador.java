/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.models;

/**
 *
 * @JK James Rios
 */
public class trabajador extends persona {
    private double salario;
    private String seguro;
    private String areaTrabajo;
    private String cargo;

    public trabajador() {
    }

    public trabajador(double salario, String seguro, String areaTrabajo, String cargo) {
        this.salario = salario;
        this.seguro = seguro;
        this.areaTrabajo = areaTrabajo;
        this.cargo = cargo;
    }

    public trabajador(double salario, String seguro, String areaTrabajo, String cargo, int idpersona, String nombre, String apellido, tipoDocumento tDocumento, String numeroDocumento) {
        super(idpersona, nombre, apellido, tDocumento, numeroDocumento);
        this.salario = salario;
        this.seguro = seguro;
        this.areaTrabajo = areaTrabajo;
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getSeguro() {
        return seguro;
    }

    public void setSeguro(String seguro) {
        this.seguro = seguro;
    }

    public String getAreaTrabajo() {
        return areaTrabajo;
    }

    public void setAreaTrabajo(String areaTrabajo) {
        this.areaTrabajo = areaTrabajo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public void mostrarInfo(persona p) {
        super.mostrarInfo(p);
        System.out.println(" ------------- |TRABAJADOR| --------------");
        System.out.println(" << |ID - TRABAJADOR| " + p.getIdpersona()
                        + " << |NOMBRE| " + p.getNombre()
                        + "  << |APELLIDOS " + p.getApellido()
                        + " << |TIPO DE DOCUMENTO| " + p.gettDocumento().getDescripción()
                        + " << |NÚMERO| " + p.getNumeroDocumento());
    }
    
    
    
}
