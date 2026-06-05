/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.VistaControl;

import static pe.edu.upeu.VistaControl.ClienteINDEX.JK;
import static pe.edu.upeu.VistaControl.ClienteINDEX.cl;
import pe.edu.upeu.utils.Lectura;
import pe.edu.upeu.utils.TrabajadorLECTURA;
import pe.edu.upeu.utils.utilitarios;

/**
 *
 * @JK James Rios
 */
public class TrabajadorINDEX {

    static Lectura JK = new Lectura();
    static TrabajadorLECTURA Tr = new TrabajadorLECTURA();
    static utilitarios u = new utilitarios();

    public static void menu() {
        System.out.println(" \n==== |MENU PRINCIPAL| ==== ");
        System.out.println("1. <<|AGREGAR|>>");
        System.out.println("2. <<|EDITAR>>");
        System.out.println("3. <<|ELIMINAR|>>");
        System.out.println("4. <<|LISTAR|>>");
        System.out.println("5. <<|RETORNAR|>>");
        System.out.println("6. <<|VOLVER|>>");

        System.out.println(" SELECCIONA UNA OPCIÓN [1-6]:");
    }

    public static void inicioTrabajador() {
        int op;
        do {
            menu();
            op = JK.entero();
            switch (op) {
                case 1 ->
                    Tr.leerAgregarTrabajador();
                case 2 ->
                    Tr.leerEditarTrabajador();
                case 3 ->
                    Tr.leerEliminarTrabajador();
                case 4 ->
                    Tr.leerListarTrabajador();
                case 5 ->
                    u.volver();
            }
        } while (op != 5);
    }
}
