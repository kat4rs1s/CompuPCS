package controlador;

import java.util.ArrayList;
import java.util.List;
import modelo.Sucursal;
import modelo.SucursalDAO;
/**
 *
 * @author Franklin
 */
public class SucursalController {
    private final SucursalDAO dao;

    public SucursalController() {
        this.dao = new SucursalDAO();
    }
        
    /** Devuelve todas las Sucursales */
    public List<Sucursal> listarSucursales() {
        try {
            return dao.listar();
        } catch (Exception e) {
            e.printStackTrace();               
            return new ArrayList<>();           
        }
    }
    
    /** Busca una Sucursal por su ID */
    public Sucursal buscarSucursal(int id) {
        try {
            return dao.buscar(id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /** Crea una nueva Sucursal */   
    public boolean crearSucursal(Sucursal s) {
        try {
            return dao.crear(s);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /** Actualiza una Sucursal existente; devuelve true si se actualizó */
    public boolean actualizarSucursal(Sucursal s) {
        try {
            return dao.actualizar(s);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /** Elimina una Sucursal por su ID */
    public boolean eliminarSucursal(int id) {
        try {
            return dao.eliminar(id);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
