/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.interfaces;

import pe.edu.upeu.models.trabajador;


/**
 *
 * @JK James Rios
 */
public interface ITrabajador {
      public void agregar(trabajador t);
      public void listar();
      public void eliminar(int ID);
      public void editar(int ID, trabajador t);
      public trabajador buscarPorId (int ID);
       
       
}
