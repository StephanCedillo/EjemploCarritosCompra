package ups.edu.ec.carrito.controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import ups.edu.ec.carrito.dao.ProductoDAO;
import ups.edu.ec.carrito.dao.ProductoDAOMemoria;
import ups.edu.ec.carrito.models.Producto;
import ups.edu.ec.carrito.views.ActualizarProductoView;
import ups.edu.ec.carrito.views.BusquedaProductoView;
import ups.edu.ec.carrito.views.CrearProductoView;
import ups.edu.ec.carrito.views.EliminarProductoView;
import ups.edu.ec.carrito.views.EnlistarProductoView;
import ups.edu.ec.carrito.views.ProductoPanel;

/**
 *
 * @author stephancedillo
 */
public class ProductoController {

    private ProductoDAO memoria;
    private CrearProductoView crearProductoView;
    private BusquedaProductoView busquedaProductoView;
    private EliminarProductoView eliminarProductoView;
    private ActualizarProductoView actualizarProductoView;
    private EnlistarProductoView enlistarProductoView;

    public ProductoController(ProductoDAOMemoria memoriaTemporal, CrearProductoView crearProductoView, BusquedaProductoView busquedaProductoView, EliminarProductoView eliminarProductoView, ActualizarProductoView actualizarProductoView,EnlistarProductoView enlistarProductoView) {
        this.memoria = memoriaTemporal;
        this.crearProductoView = crearProductoView;
        this.busquedaProductoView = busquedaProductoView;
        this.eliminarProductoView = eliminarProductoView;
        this.actualizarProductoView = actualizarProductoView;
        this.enlistarProductoView = enlistarProductoView;
        configurarEventos();

    }

    public void configurarEventos() {
        configurarEventosCrearProducto();
        configurarEventosBusquedaProducto();
        configurarEventosEliminarProducto();
        configurarEventosActualizarProducto();
        configurarEventosEnlistarProducto();

    }
    
    public void crearProducto() {
        int codigo = Integer.parseInt(crearProductoView.getTxtCodigo().getText());
        String nombre = (crearProductoView.getTxtNombre().getText());
        double precio = Double.parseDouble(crearProductoView.getTxtPrecio().getText());

        memoria.crear(new Producto(codigo, nombre, precio));
        mostrarInformacion("Producto creado exitosamente", crearProductoView);

    }

    public void buscarProducto() {
        Producto productoEncontrado = memoria.buscar(Integer.parseInt(busquedaProductoView.getTxtCodigo().getText()));

        if (productoEncontrado != null) {

            busquedaProductoView.getTxtNombreBuscado().setText((productoEncontrado.getNombre()));
            busquedaProductoView.getTxtPrecioBuscado().setText(String.valueOf(productoEncontrado.getPrecio()));

        } else {
            mostrarInformacion("No se encontro el producto", busquedaProductoView);
        }

    }

    private void eliminarProducto() {
        Producto productoEncontrado = memoria.buscar(Integer.parseInt(eliminarProductoView.getTxtCodigo().getText()));

        if (productoEncontrado != null) {
            int confirm = JOptionPane.showConfirmDialog(eliminarProductoView, "Estas seguro que quieres eliminar??");
            if (confirm == 0) {
                memoria.eliminar(Integer.parseInt(eliminarProductoView.getTxtCodigo().getText()));
            }

        } else {
            mostrarInformacion("Producto no encontrado", eliminarProductoView);
        }
    }

    private void buscarEliminarProducto() {
        Producto productoEncontrado = memoria.buscar(Integer.parseInt(eliminarProductoView.getTxtCodigo().getText()));

        if (productoEncontrado != null) {
            eliminarProductoView.getTxtNombreBuscado().setText(productoEncontrado.getNombre());
            eliminarProductoView.getTxtPrecioBuscado().setText(String.valueOf(productoEncontrado.getPrecio()));

        } else {
            mostrarInformacion("No se encontro el producto", eliminarProductoView);
        }

    }

    private void actualizarProducto() {

        String nombre = actualizarProductoView.getTxtNombreBuscado().getText();
        double precio = Double.parseDouble(actualizarProductoView.getTxtPrecioBuscado().getText());

        boolean resultado = memoria.actualizar(
                new Producto(Integer.parseInt(actualizarProductoView.getTxtCodigo().getText()), nombre, precio));
        if (resultado) {
            mostrarInformacion("Se encontro el producto", actualizarProductoView);
        } else {
            mostrarInformacion("no se encontro el producto", actualizarProductoView);
        }
    }

    private void buscarActualizarProducto() {
        Producto productoEncontrado = memoria.buscar(Integer.parseInt(actualizarProductoView.getTxtCodigo().getText()));

        if (productoEncontrado != null) {
            actualizarProductoView.getTxtNombreBuscado().setText(productoEncontrado.getNombre());
            actualizarProductoView.getTxtPrecioBuscado().setText(String.valueOf(productoEncontrado.getPrecio()));

        } else {
            mostrarInformacion("No se encontro el producto", actualizarProductoView);
        }
    }

    public void mostrarInformacion(String mensaje, JInternalFrame frame) {
        JOptionPane.showMessageDialog(frame, mensaje);
    }

    public void enlistarProductos() {
        
        enlistarProductoView.cargarDatos(memoria.listar());
    }

    
    private void configurarEventosActualizarProducto() {
        actualizarProductoView.getBtnActualizar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarProducto();
            }
        });

        actualizarProductoView.getBtnBuscar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarActualizarProducto();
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

        eliminarProductoView.getBtnBuscar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarEliminarProducto();
            }
        });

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

    private void configurarEventosEnlistarProducto() {
        enlistarProductoView.getBtnEnlistar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("llamado");
                enlistarProductos();

            }
        });
    }
}
