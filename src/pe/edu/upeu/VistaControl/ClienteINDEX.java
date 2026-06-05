/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.VistaControl;

import pe.edu.upeu.utils.Lectura;
import pe.edu.upeu.utils.clienteLECTURA;
import pe.edu.upeu.utils.utilitarios;

/**
 *
 * @JK James Rios
 */
public class ClienteINDEX {

    static Lectura JK = new Lectura();
    static clienteLECTURA cl = new clienteLECTURA();
    static utilitarios u = new utilitarios();

    //  CRUD - MENU
    public static void menu() {
        System.out.println(" \n========= |MENU PRINCIPAL| ======= ");
        System.out.println("1. <<|AGREGAR|>>");
        System.out.println("2. <<|EDITAR>>");
        System.out.println("3. <<|ELIMINAR|>>");
        System.out.println("4. <<|LISTAR|>>");
        System.out.println("5. <<|RETORNAR|>>");
        System.out.println("6. <<|VOLVER|>>");

        System.out.println(" SELECCIONA UNA OPCIÓN [1-6]:");
    }

    public static void inicioCliente() {
        int op;
        do {
            menu();
            op = JK.entero();
            switch (op) {
                case 1 ->
                    cl.leerAgregarCliente();
                case 2 ->
                    cl.leerEditarCliente();
                case 3 ->
                    cl.leerEliminarCliente();
                case 4 ->
                    cl.leerListarCliente();
                case 5 ->
                    u.volver();
            }
        } while (op != 5);
    }
}
