/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.utils;

import pe.edu.upeu.implementación.TrabajadorImpl;
import pe.edu.upeu.interfaces.ITrabajador;
import pe.edu.upeu.models.tipoDocumento;
import pe.edu.upeu.models.trabajador;

/**
 *
 * @JK James Rios
 */
public class TrabajadorLECTURA {
     static Lectura JK = new Lectura();
    static ITrabajador CRUDIMPL = new TrabajadorImpl();

    // AGREGAR TRABAJADOR
    public void leerAgregarTrabajador() {
        trabajador tr = new trabajador();
        tipoDocumento tp = new tipoDocumento();

        System.out.println(" ---- |AGREGAR TRABAJADOR| ---- ");
        System.out.print(" |INGRESA EL ID QUE DESEA AGREGAR| ");
        tr.setIdpersona(JK.entero());

        System.out.println(" << |NOMBRE| ");
        tr.setNombre(JK.cadena());

        System.out.println(" << |APELLIDOS|");
        tr.setApellido(JK.cadena());

        System.out.println(" << |TIPO DE DOCUMENTO| ");
        tp.setDescripción(JK.cadena());
        tr.settDocumento(tp);

        System.out.println(" << |NÚMERO DE DOCUMENTO| ");
        tr.setNumeroDocumento(JK.cadena());

        System.out.println(" << |SALARIO| ");
        tr.setSalario(JK.decimal());

        System.out.println(" << |SEGURO| ");
        tr.setSeguro(JK.cadena());

        System.out.println(" << |ÁREA DE TRABAJO| ");
        tr.setAreaTrabajo(JK.cadena());

        System.out.println(" << |CARGO| ");
        tr.setCargo(JK.cadena());
        CRUDIMPL.agregar(tr); // ENVIANDO DATOS
        
    }
    // LISTAR TRABAJADORES 
    public void leerListarTrabajador() {
        CRUDIMPL.listar(); // ENVIANDO DATOS
        
    }
    // ELIMINAR TRABAJADOR
    public void leerEliminarTrabajador() {
        leerListarTrabajador();
        System.out.println(" |INGRESA EL ID DEL TRABAJADOR A ELIMINAR|  ");
        int ID = JK.entero();
        CRUDIMPL.eliminar(ID); // ENVIANDO DATOS
        
    }
    // EDITAR DATOS DEL TRABAJADOR   
    public void leerEditarTrabajador() {
        trabajador tr = new trabajador();
        tipoDocumento tp = new tipoDocumento();

        System.out.print("------ |EDITAR TRABAJADOR| ----- ");
        System.out.print(" |INGRESA EL ID QUE DESEA EDITAR| ");
        int ID = JK.entero();
        
        tr = CRUDIMPL.buscarPorId(ID);
        
        if (tr!= null) {
            System.out.print(" << |NOMBRE EDITADO| ");
        tr.setNombre(JK.cadena());

        System.out.print(" << |APELLIDOS EDITADOS| ");
        tr.setApellido(JK.cadena());

        System.out.print(" << |TIPO DE DOCUMENTO EDITADO| ");
        tp.setDescripción(JK.cadena());
        tr.settDocumento(tp);

        System.out.print(" << |NÚMERO DE DOCUMENTO EDITADO| ");
        tr.setNumeroDocumento(JK.cadena());

        System.out.print(" << |SALARIO EDITADO| ");
        tr.setSalario(JK.decimal());

        System.out.print(" << |SEGURO EDITADO| ");
        tr.setSeguro(JK.cadena());

        System.out.print(" << |ÁREA DE TRABAJO EDITADO| ");
        tr.setAreaTrabajo(JK.cadena());

        System.out.print(" << |CARGO EDITADO| ");
        tr.setCargo(JK.cadena());
        CRUDIMPL.editar(ID, tr); // ENVIANDO DATOS
        }else{
            System.out.println(" NO EXISTE EL ID DEL TRABAJADOR ");
        }
    }
}


