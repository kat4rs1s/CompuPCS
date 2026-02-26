package controlador;

import java.util.ArrayList;
import java.util.List;
import modelo.Producto;
import modelo.ProductoDAO;

public class ProductoController {
    private final ProductoDAO dao;

    public ProductoController() {
        this.dao = new ProductoDAO();
    }

    /** Devuelve todos los productos */
    public List<Producto> listarProductos() {
        try {
            return dao.listar();
        } catch (Exception e) {
            e.printStackTrace();                // para debug
            return new ArrayList<>();           // lista vacía si hay error
        }
    }

    /** Busca un producto por su ID_Producto */
    public Producto buscarProducto(int idProducto) {
        try {
            return dao.buscar(idProducto);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /** Crea un nuevo producto; devuelve true si se insertó correctamente */
    public boolean crearProducto(Producto p) {
        try {
            return dao.crear(p);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /** Actualiza un producto existente; devuelve true si se actualizó */
    public boolean actualizarProducto(Producto p) {
        try {
            return dao.actualizar(p);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /** Elimina un producto por su ID_Producto; devuelve true si se eliminó */
    public boolean eliminarProducto(int idProducto) {
        try {
            return dao.eliminar(idProducto);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}