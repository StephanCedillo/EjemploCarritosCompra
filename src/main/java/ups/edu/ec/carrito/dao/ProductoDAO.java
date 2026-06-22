/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ups.edu.ec.carrito.dao;

import java.util.ArrayList;
import java.util.List;
import ups.edu.ec.carrito.models.Producto;

/**
 *
 * @author stephancedillo
 */
public interface ProductoDAO {
    
    void crear(Producto producto);
    Producto buscar(int codigo);
    boolean actualizar(Producto producto);
    boolean eliminar(int codigo);
    List<Producto> listar();

    
}
