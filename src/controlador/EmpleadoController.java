package controlador;

import java.util.ArrayList;
import java.util.List;
import modelo.Empleado;
import modelo.EmpleadoDAO;

public class EmpleadoController {
    private final EmpleadoDAO dao;
    
    public EmpleadoController(){
        this.dao = new EmpleadoDAO();
    }

    /** Devuelve todos los empleados */
    public List<Empleado> listarEmpleados() {
        try {
            return dao.listar();
        } catch (Exception e) {
            e.printStackTrace();                // para debug
            return new ArrayList<>();           // lista vacía si hay error
        }
    }
    

    /** Busca un empleado por su ID */
    public Empleado buscarEmpleado(int id) {
        try {
            return dao.buscar(id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /** Crea un nuevo empleado */   
    public boolean crearEmpleado(Empleado em) {
        try {
            return dao.crear(em);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    

    /** Actualiza un producto existente; devuelve true si se actualizó */
    public boolean actualizarEmpleado(Empleado em) {
        try {
            return dao.actualizar(em);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    

    /** Elimina un empleado por su ID */
    public boolean eliminarEmpleado(int id) {
        try {
            return dao.eliminar(id);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
