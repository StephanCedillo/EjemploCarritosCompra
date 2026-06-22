/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.edu.ec.carrito.dao;

import java.util.ArrayList;
import java.util.List;
import ups.edu.ec.carrito.models.Producto;

/**
 *
 * @author stephancedillo
 */
public class ProductoDAOMemoria implements ProductoDAO {

    private List<Producto> lista;

    
    public ProductoDAOMemoria() {
        lista = new ArrayList<>();
    }

    @Override
    public void crear(Producto producto) {
        lista.add(producto);
    }

    @Override
    public Producto buscar(int codigo) {
        for (Producto producto : lista) {

            if (producto.getCodigo() == codigo) {
                return producto;
            }
        }
        return null;

    }

    @Override
    public boolean actualizar( Producto producto) {
        for (int i = 0; i < lista.size(); i++) {
            Producto productoEncontrado = lista.get(i);
            if (productoEncontrado.getCodigo() == producto.getCodigo()) {
                lista.set(i, producto);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean eliminar(int codigo) {
        Producto productoEncontrado = buscar(codigo);
        if (productoEncontrado != null) {
            lista.remove(productoEncontrado);
            return true;
        }
        return false;

    }

    @Override
    public List<Producto> listar() {
        return lista;
    }

}
