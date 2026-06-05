/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.implementación;

import java.util.ArrayList;
import pe.edu.upeu.interfaces.ITrabajador;
import pe.edu.upeu.models.cliente;
import pe.edu.upeu.models.trabajador;

/**
 *
 * @JK James Rios
 */
public class TrabajadorImpl implements ITrabajador{
    private static ArrayList<trabajador> JK = new ArrayList<>();

    @Override
    // AGREGAR
    public void agregar(trabajador t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    // LISTAR
    public void listar() {
        if (JK.isEmpty()) {
            System.out.println(" ---- |NO HAY TRABAJADORES REGISTRADOS| ---- ");
        } else {
            int i = 1;
            for (trabajador tr : JK) {
                System.out.println(i + ":");
                tr.mostrarInfo(tr);
                System.out.println(" <<< |SALARIO| " + tr.getSalario());
                System.out.println(" <<< |SEGURO| " + tr.getSeguro());
                System.out.println(" <<< |ÁREA DE TRABAJO| " + tr.getAreaTrabajo());
                System.out.println(" <<< |CARGO| " + tr.getCargo());
                i++;
            }
        }
    }

    @Override
    // ELIMINAR
    public void eliminar(int ID) {
       trabajador t = buscarPorId(ID);
        if (t != null) {
            JK.remove(t);
            System.out.println(" <<< TRABAJADOR CON EL ID: " + ID + " -- HA SIDO ELEMINADO -- ");
        } else {
            System.out.println(" --- NO EXISTE UN TRABAJADOR POR EL ID --- " + ID);
        }
    }

    @Override
    // EDITAR
    public void editar(int ID, trabajador t) {
        trabajador trb = new trabajador();

        trb.setNombre(t.getNombre());
        trb.setApellido(t.getApellido());
        trb.settDocumento(t.gettDocumento());
        trb.setNumeroDocumento(t.getNumeroDocumento());
        trb.setSalario(t.getSalario());
        trb.setSeguro(t.getSeguro());
        trb.setAreaTrabajo(t.getAreaTrabajo());
        trb.setCargo(t.getCargo());
        trb.setIdpersona(ID);
        System.out.println(" <<< TRABAJADOR ENCONTRADO CON EL ID: " + ID);

    }

    @Override
    // BÚSQUEDA DEL CLIENTE POR ID
    public trabajador buscarPorId(int ID) {
        for (trabajador tr : JK) {
            if (tr.getIdpersona() == ID) {
                return tr;
            }
        }
        return null;
    }
}

