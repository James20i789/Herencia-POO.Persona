/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.upeu.interfaces;

import pe.edu.upeu.models.cliente;

/**
 *
 * @JK James Rios
 */
public interface ICliente {

    public void agregar(cliente C);

    public void Listar();

    public void eliminar(int ID);
    
    public void editar(int ID, cliente c);
    
    public cliente buscarPorId (int ID);
}
