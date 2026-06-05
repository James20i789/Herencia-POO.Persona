/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.utils;

import pe.edu.upeu.implementación.ClienteImpl;
import pe.edu.upeu.interfaces.ICliente;
import pe.edu.upeu.models.cliente;
import pe.edu.upeu.models.tipoDocumento;

/**
 *
 * @JK James Rios
 */
public class clienteLECTURA {
    static Lectura JK = new Lectura();
    static ICliente CRUDIMPL = new ClienteImpl(); // POLIMORFISMO
    
    // AGREGAR CLIENTE
    public void leerAgregarCliente(){
        cliente cl = new cliente();
        tipoDocumento tp = new tipoDocumento();
        
        System.out.print(" ------ |AGREGAR CLIENTE| ------ ");
        System.out.print("  |INGRESA EL ID QUE DESEA AGREGAR|  ");
        cl.setIdpersona(JK.entero());
        
        System.out.print(" << |NOMBRE| ");
        cl.setNombre(JK.cadena());
        
        System.out.print(" << |APELLIDO| ");
        cl.setApellido(JK.cadena());
        
        System.out.print(" << |TIPO DE DOCUMENTO| ");
        tp.setDescripción(JK.cadena());
        cl.settDocumento(tp);
        
        System.out.print(" << |NÚMERO DE DOCUMENTO| ");
        cl.setNumeroDocumento(JK.cadena());
        
        System.out.print(" << |TIPO DE CONTACTO| ");
        cl.setInfoDeContacto(JK.cadena());
        
        System.out.print(" << |TIPO CLIENTE| ");
        cl.setTipoCliente(JK.cadena());
        CRUDIMPL.agregar(cl); // ENVIANDO LOS DATOS A LA LÓGICA DEL NEGOCIO
        
    }
    // EDITAR CLIENTE
    public void leerEditarCliente(){
        cliente cl = new cliente();
        tipoDocumento tp = new tipoDocumento();
        
        System.out.print(" --- |EDITAR CLIENTE| --- ");
        System.out.print(" |INGRESA EL ID A EDITAR| ");
        int ID = JK.entero();
        
        cl  = CRUDIMPL.buscarPorId(ID);
        if (cl!= null) {
            System.out.print(" << |NOMBRE EDITADO| ");
        
        cl.setNombre(JK.cadena());
        System.out.print(" << |APELLIDO EDITADO| ");
        cl.setApellido(JK.cadena());
        
        System.out.print(" << |TIPO DE DOCUMENTO EDITADO| ");
        tp.setDescripción(JK.cadena());
        cl.settDocumento(tp);
        
        System.out.print(" << |NÚMERO DE DOCUMENTO EDITADO| ");
        cl.setNumeroDocumento(JK.cadena());
        
        System.out.print(" << |TIPO DE CONTACTO EDITADO| ");
        cl.setInfoDeContacto(JK.cadena());
        
        System.out.print(" << |TIPO CLIENTE EDITADO| ");
        cl.setTipoCliente(JK.cadena());
        CRUDIMPL.editar(ID, cl); // ENVIANDO LOS DATOS A LA LÓGICA DEL NEGOCIO
        }else{
            System.out.println(" NO EXISTE EL ID DEL CLIENTE ");
        }
    }
    // ELIMINAR CLIENTE
    public void leerEliminarCliente(){
        leerListarCliente();
        System.out.print(" << |INGRESA EL ID A ELIMINAR| ");
        int ID = JK.entero();
        CRUDIMPL.eliminar(ID); // ENVIANDO LOS DATOS A LA LÓGICA DEL NEGOCIO
  
        
    }
    // LISTAR CLIENTE
    public void leerListarCliente(){
       CRUDIMPL.Listar();// ENVIANDO LOS DATOS A LA LÓGICA DEL NEGOCIO
}
    
    }



