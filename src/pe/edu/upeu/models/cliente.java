/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.models;

/**
 *
 * @JK James Rios
 */
public class cliente extends persona {

    private String infoDeContacto;
    private String tipoCliente;

    public cliente() {
    }

    public cliente(String infoDeContacto, String tipoCliente) {
        this.infoDeContacto = infoDeContacto;
        this.tipoCliente = tipoCliente;
    }

    public cliente(String infoDeContacto, String tipoCliente, int idpersona, String nombre, String apellido, tipoDocumento tDocumento, String numeroDocumento) {
        super(idpersona, nombre, apellido, tDocumento, numeroDocumento);
        this.infoDeContacto = infoDeContacto;
        this.tipoCliente = tipoCliente;
    }

    public String getInfoDeContacto() {
        return infoDeContacto;
    }

    public void setInfoDeContacto(String infoDeContacto) {
        this.infoDeContacto = infoDeContacto;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    @Override
    public void mostrarInfo(persona p) {
        super.mostrarInfo(p); 
        System.out.println(p + ":");
                System.out.println(" -------- |CLIENTE| ---------");
                System.out.println(" |ID| CLIENTE: " + p.getIdpersona());
                System.out.println(" << NOMBRE: " + p.getNombre());
                System.out.println(" << APELLIDOS: " + p.getApellido());
                System.out.println(" << TIPO DOCUMENTO: " + p.gettDocumento().getDescripción());
                System.out.println(" << NÚMERO: " + p.getNumeroDocumento());
    }
    
}
