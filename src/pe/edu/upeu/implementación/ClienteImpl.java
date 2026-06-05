/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.implementación;

import java.util.ArrayList;
import pe.edu.upeu.interfaces.ICliente;
import pe.edu.upeu.models.cliente;

/**
 *
 * @JK James Rios
 */
public class ClienteImpl implements ICliente{
    
    private static ArrayList<cliente> JK = new ArrayList<>();


    @Override
    // AGREGAR
    public void agregar(cliente C) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    // LISTAR
    public void Listar() {
         if (JK.isEmpty()) {
            System.out.println(" ---- |NO HAY CLIENTES REGISTRADOS| ---- ");
        } else {
            int i = 1;
            for (cliente cl : JK) {
                System.out.println(i + ":");
                cl.mostrarInfo(cl);
                System.out.println(" <<< |INFORMACIÓN DEL CONTACTO| " + cl.getInfoDeContacto());
                System.out.println(" <<< |TIPO - CLIENTE| " + cl.getTipoCliente());
                i++;
            }
        }
    }

    @Override
    // ELIMINAR
    public void eliminar(int ID) {
       cliente c = buscarPorId(ID);
        if (c != null) {
            JK.remove(c);
            System.out.println(" <<< CLIENTE CON EL ID: " + ID + " Ha sido eliminado .... ");
        } else {
            System.out.println(" --- NO EXISTE UN CLIENTE POR EL ID --- " + ID);
        }
    }

    @Override
    // EDITAR
    public void editar(int ID, cliente c) {
        cliente CLT = new cliente();
        CLT.setNombre(c.getNombre());
        CLT.setApellido(c.getApellido());
        CLT.settDocumento(c.gettDocumento());
        CLT.setNumeroDocumento(c.getNumeroDocumento());
        CLT.setTipoCliente(c.getTipoCliente());
        CLT.setInfoDeContacto(c.getInfoDeContacto());
        CLT.setIdpersona(c.getIdpersona());

        System.out.println(" <<< CLIENTE EDITADO CON EL ID: " + ID);
    }
    // BÚSQUEDA DEL CLIENTE POR ID
    @Override
    public cliente buscarPorId(int ID) {
        for (cliente cl : JK) {
            if (cl.getIdpersona() == ID) {
                return cl;

            }
        }
        return null;
    }
}
