package ups.edu.ec.carrito.controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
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

    private ArrayList<Producto> productos = new ArrayList<>();

    private Producto producto;
    private CrearProductoView crearProductoView;
    private BusquedaProductoView busquedaProductoView;
    private EliminarProductoView eliminarProductoView;
    private ActualizarProductoView actualizarProductoView;

    public ProductoController() {

    }

    public ProductoController(CrearProductoView crearProductoView) {
        this.crearProductoView = crearProductoView;
        configurarEventosCrearProducto();
    }

    public ProductoController(BusquedaProductoView busquedaProductoView) {
        this.busquedaProductoView = busquedaProductoView;
        configurarEventosBusquedaProducto();
    }

    public ProductoController(EliminarProductoView eliminarProductoView) {
        this.eliminarProductoView = eliminarProductoView;
        configurarEventosEliminarProducto();
    }

    public ProductoController(ActualizarProductoView actualizarProductoView) {
        this.actualizarProductoView = actualizarProductoView;
        configurarEventosActualizarProducto();
    }

    public void crearProducto() {
        int codigo = Integer.parseInt(crearProductoView.getTxtCodigo().getText());
        String nombre = (crearProductoView.getTxtNombre().getText());
        Double precio = Double.parseDouble(crearProductoView.getTxtPrecio().getText());

        producto = new Producto(codigo, nombre, precio);

        productos.add(producto);

    }

    public void configurarEventosCrearProducto() {

        crearProductoView.getBtnAceptar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                crearProducto();
            }
        });
    }

    public void buscarProducto() {
        for (Producto producto : productos) {
            if (producto.getCodigo() == Integer.parseInt(crearProductoView.getTxtCodigo().getText())) {
                System.out.println("Se encontro el producto");
                busquedaProductoView.getTxtCodigoBuscado().setText(String.valueOf(producto.getCodigo()));
                busquedaProductoView.getTxtNombreBuscado().setText(String.valueOf(producto.getNombre()));
                busquedaProductoView.getTxtPrecioBuscado().setText(String.valueOf(producto.getPrecio()));
                return;
            }
        }
        busquedaProductoView.getTxtCodigoBuscado().setText("No encontrado");
        busquedaProductoView.getTxtNombreBuscado().setText("No encontrado");
        busquedaProductoView.getTxtPrecioBuscado().setText("No encontrado");
        System.out.println("No se encontro el producto");

    }

    private void configurarEventosBusquedaProducto() {
        busquedaProductoView.getBtnBuscar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarProducto();

            }
        });
    }

    private void eliminarProducto() {
        Producto productoEliminar;
        for (Producto producto : productos) {
            if (producto.getCodigo() == Integer.parseInt(eliminarProductoView.getTxtCodigo().getText())) {
                productoEliminar = producto;
                productos.remove(productoEliminar);
                eliminarProductoView.getTxtRespuesta().setText("Producto Eliminado" + productoEliminar.getCodigo());
                break;
            }
        }
        eliminarProductoView.getTxtRespuesta().setText("Producto no encontrado");

    }

    private void configurarEventosEliminarProducto() {
        eliminarProductoView.getBtnEliminar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarProducto();
            }
        });

    }

    private void actualizarProducto(Producto pActualizar) {

        pActualizar.setCodigo(Integer.parseInt(actualizarProductoView.getTxtCodigoBuscado().getText()));
        pActualizar.setNombre(actualizarProductoView.getTxtNombreBuscado().getText());
        pActualizar.setPrecio(Double.parseDouble(actualizarProductoView.getTxtPrecioBuscado().getText()));

    }

    public Producto buscarProductoActualizar() {
        for (Producto producto : productos) {
            if (producto.getCodigo() == Integer.parseInt(actualizarProductoView.getTxtCodigo().getText())) {
                System.out.println("Se encontro el producto");

                return producto;
            }
        }

        return null;

    }
    private Producto pActualizar;

    private void configurarEventosActualizarProducto() {

        actualizarProductoView.getBtnBuscar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pActualizar = buscarProductoActualizar();
            }
        });
        actualizarProductoView.getBtnActualizar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (pActualizar != null) {
                    actualizarProducto(pActualizar);
                } else {
                    System.out.println("Producto no encontrado");
                }
            }
        });

    }

}
