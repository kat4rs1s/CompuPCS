
package controlador;

import java.util.ArrayList;
import java.util.List;
import modelo.Inventario;
import modelo.InventarioDAO;

/**
 *
 * @author Franklin
 */
public class InventarioController {
    private final InventarioDAO dao;

    public InventarioController() {
        this.dao = new InventarioDAO();
    }
    
    /** Devuelve todos los inventarios */
    public List<Inventario> listarInventarios() {
        try {
            return dao.listar();
        } catch (Exception e) {
            e.printStackTrace();                // para debug
            return new ArrayList<>();           // lista vacía si hay error
        }
    }
    
    /** Busca un inventario por su ID */
    public Inventario buscarInventario(int id) {
        try {
            return dao.buscar(id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /** Crea un nuevo Inventario */   
    public boolean crearInventario(Inventario i) {
        try {
            return dao.crear(i);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /** Actualiza un inventario existente; devuelve true si se actualizó */
    public boolean actualizarInventario(Inventario i) {
        try {
            return dao.actualizar(i);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /** Elimina un inventario por su ID */
    public boolean eliminarInventario(int id) {
        try {
            return dao.eliminar(id);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
