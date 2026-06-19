package ups.edu.ec.carrito.controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;
import ups.edu.ec.carrito.dao.ProductoDAOMemoria;
import ups.edu.ec.carrito.models.Producto;
import ups.edu.ec.carrito.views.ActualizarProductoView;
import ups.edu.ec.carrito.views.BusquedaProductoView;
import ups.edu.ec.carrito.views.CrearProductoView;
import ups.edu.ec.carrito.views.EliminarProductoView;

/**
 *
 * @author stephancedillo
 */
public class ProductoController {

    private ProductoDAOMemoria memoriaTemporal;
    private CrearProductoView crearProductoView;
    private BusquedaProductoView busquedaProductoView;
    private EliminarProductoView eliminarProductoView;
    private ActualizarProductoView actualizarProductoView;
    

    public ProductoController() {

    }

    public ProductoController(ProductoDAOMemoria memoriaTemporal,CrearProductoView crearProductoView, BusquedaProductoView busquedaProductoView, EliminarProductoView eliminarProductoView, ActualizarProductoView actualizarProductoView) {
        this.memoriaTemporal = memoriaTemporal;
        this.crearProductoView = crearProductoView;
        this.busquedaProductoView = busquedaProductoView;
        this.eliminarProductoView = eliminarProductoView;
        this.actualizarProductoView = actualizarProductoView;
        configurarEventos();
       
    }
    
    public void configurarEventos(){
        configurarEventosCrearProducto();
        configurarEventosBusquedaProducto();
        configurarEventosEliminarProducto();
        configurarEventosActualizarProducto();
        
    }
    

    public ProductoController(JInternalFrame ventana, ProductoDAOMemoria memoriaTemporal) {
        this.memoriaTemporal = memoriaTemporal;
    }

    
  
    public void crearProducto() {
        int codigo = Integer.parseInt(crearProductoView.getTxtCodigo().getText());
        String nombre = (crearProductoView.getTxtNombre().getText());
        Double precio = Double.parseDouble(crearProductoView.getTxtPrecio().getText());

        memoriaTemporal.crear(new Producto(codigo, nombre, precio));
        mostrarInformacion("Producto creado exitosamente");

    }

    public void buscarProducto() {
        Producto productoEncontrado = memoriaTemporal.buscar(Integer.parseInt(busquedaProductoView.getTxtCodigo().getText()));

        if (productoEncontrado != null) {
            busquedaProductoView.getTxtCodigoBuscado().setText(String.valueOf(productoEncontrado.getCodigo()));
            busquedaProductoView.getTxtNombreBuscado().setText(String.valueOf(productoEncontrado.getNombre()));
            busquedaProductoView.getTxtPrecioBuscado().setText(String.valueOf(productoEncontrado.getPrecio()));

        } else {
            mostrarInformacion("No se encontro el producto");
        }

    }

    private void eliminarProducto() {
        Producto productoEncontrado = memoriaTemporal.buscar(Integer.parseInt(eliminarProductoView.getTxtCodigo().getText()));
        
        if (productoEncontrado != null) {
            eliminarProductoView.getTxtCodigoBuscado().setText(String.valueOf(productoEncontrado.getCodigo()));
            eliminarProductoView.getTxtNombreBuscado().setText(String.valueOf(productoEncontrado.getNombre()));
            eliminarProductoView.getTxtPrecioBuscado().setText(String.valueOf(productoEncontrado.getPrecio()));
            
            int confirm = JOptionPane.showConfirmDialog(new JInternalFrame(), "Estas seguro que quieres eliminar??");
            if(confirm == 0){
                 memoriaTemporal.eliminar(Integer.parseInt(eliminarProductoView.getTxtCodigo().getText()));
            }
                   
        } else {
            mostrarInformacion("Producto no encontrado");
        }
    }

    public void configurarEventosCrearProducto() {

        crearProductoView.getBtnAceptar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                crearProducto();
            }
        });
    }

    private void configurarEventosBusquedaProducto() {
        busquedaProductoView.getBtnBuscar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarProducto();

            }
        });
    }

    private void configurarEventosEliminarProducto() {
        eliminarProductoView.getBtnEliminar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarProducto();
            }
        });

    }

    private void actualizarProducto() {

        int codigo = Integer.parseInt(actualizarProductoView.getTxtCodigo().getText());
        String nombre = actualizarProductoView.getTxtNombreBuscado().getText();
        double precio = Double.parseDouble(actualizarProductoView.getTxtPrecioBuscado().getText());

        boolean resultado = memoriaTemporal.actualizar(
                Integer.parseInt(actualizarProductoView.getTxtCodigo().getText()),
                new Producto(Integer.parseInt(actualizarProductoView.getTxtCodigo().getText()), nombre, precio));
        if (resultado) {
            mostrarInformacion("Se encontro el producto");
        } else {
            mostrarInformacion("no se encontro el producto");
        }
    }

    private void configurarEventosActualizarProducto() {
        actualizarProductoView.getBtnActualizar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                actualizarProducto();

            }
        });

    }

    public void mostrarInformacion(String mensaje) {
        JOptionPane.showMessageDialog(new JInternalFrame(), mensaje);
    }
  

}
