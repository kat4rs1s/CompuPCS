package controlador;

import java.util.ArrayList;
import java.util.List;
import modelo.Cliente;
import modelo.ClienteDAO;

/**
 *
 * @author Franklin
 */
public class ClienteController {
    private final ClienteDAO dao;

    public ClienteController() {
        this.dao = new ClienteDAO();
    }
    
    /** Devuelve todos los CLIENTES */
    public List<Cliente> listarClientes() {
        try {
            return dao.listar();
        } catch (Exception e) {
            e.printStackTrace();                // para debug
            return new ArrayList<>();           // lista vacía si hay error
        }
    }
    
    /** Busca un CLIENTE por su ID_Cliente */
    public Cliente buscarCliente(int idCliente) {
        try {
            return dao.buscar(idCliente);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /** Crea un nuevo CLIENTE; devuelve true si se insertó correctamente */
    public boolean crearCliente(Cliente c) {
        try {
            return dao.crear(c);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /** Actualiza un CLIENTE existente; devuelve true si se actualizó */
    public boolean actualizarCliente(Cliente c) {
        try {
            return dao.actualizar(c);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /** Elimina un CLIENTE por su ID_Cliente; devuelve true si se eliminó */
    public boolean eliminarCliente(int idCliente) {
        try {
            return dao.eliminar(idCliente);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
