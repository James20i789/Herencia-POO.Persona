/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.VistaControl;

import static pe.edu.upeu.VistaControl.TrabajadorINDEX.JK;
import static pe.edu.upeu.VistaControl.TrabajadorINDEX.Tr;
import pe.edu.upeu.utils.Lectura;
import pe.edu.upeu.utils.clienteLECTURA;
import pe.edu.upeu.utils.utilitarios;

/**
 *
 * @JK James Rios
 */
public class IndexPrincipal {

    static Lectura JK = new Lectura();
    static ClienteINDEX cl = new ClienteINDEX();
    static TrabajadorINDEX Tr = new TrabajadorINDEX();
    static utilitarios u = new utilitarios();

    public static void menu() {
        System.out.println(" \n===== |MENU PRINCIPAL| ===== ");
        System.out.println("1. <<|RESERVA|>>");
        System.out.println("2. <<|TRABAJADOR>>");
        System.out.println("3. <<|SALIR|>>");
        System.out.println(" SELECCIONA UNA OPCIÓN [1-3]:");
    }

    public static void inicio() {
        int op;
        do {
            menu();
            op = JK.entero();
            switch (op) {
                case 1 ->
                    cl.inicioCliente();
                case 2 ->
                    Tr.inicioTrabajador();
                case 3 ->
                    u.salir();
            }
        } while (op != 3);
    }
}
