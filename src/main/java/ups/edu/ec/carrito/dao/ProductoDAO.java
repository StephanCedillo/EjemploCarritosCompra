/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ups.edu.ec.carrito.dao;

import ups.edu.ec.carrito.models.Producto;

/**
 *
 * @author stephancedillo
 */
public interface ProductoDAO {
    
    void crear(Producto producto);
    Producto buscar(int codigo);
    boolean actualizar(int codigo,Producto producto);
    boolean eliminar(int codigo);
}
