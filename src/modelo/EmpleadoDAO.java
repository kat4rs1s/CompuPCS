package modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.util.CConexion;

public class EmpleadoDAO {

    // 1. LISTAR TODOS LOS EMPLEADOS
    public List<Empleado> listar() throws Exception {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM Empleados";

        try (Connection conexion = new CConexion().establecerConexion();
             Statement statement = conexion.createStatement();
             ResultSet result_Set = statement.executeQuery(sql)) {

            while (result_Set.next()) {
                Empleado em = new Empleado();
                em.setID_Empleado(result_Set.getInt("ID_Empleado"));
                em.setNombres(result_Set.getString("Nombres"));
                em.setApellidos(result_Set.getString("Apellidos"));
                em.setDNI(result_Set.getString("DNI"));
                em.setCargo(result_Set.getString("Cargo"));
                em.setTelefono(result_Set.getString("Telefono"));
                em.setSueldo(result_Set.getDouble("Sueldo"));
                em.setID_Sucursal(result_Set.getInt("ID_Sucursal"));
                lista.add(em);
            }
        }

        return lista;
    }

    // 2. BUSCAR UN EMPLEADO POR SU ID
    public Empleado buscar(int idEmpleado) throws Exception {
        String sql = "SELECT * FROM Empleados WHERE ID_Empleado = ?";

        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setInt(1, idEmpleado);

            try (ResultSet result_Set = prepared_Statement.executeQuery()) {
                if (result_Set.next()) {
                    Empleado em = new Empleado();
                    em.setID_Empleado(result_Set.getInt("ID_Empleado"));
                    em.setNombres(result_Set.getString("Nombres"));
                    em.setApellidos(result_Set.getString("Apellidos"));
                    em.setDNI(result_Set.getString("DNI"));
                    em.setCargo(result_Set.getString("Cargo"));
                    em.setTelefono(result_Set.getString("Telefono"));
                    em.setSueldo(result_Set.getDouble("Sueldo"));
                    em.setID_Sucursal(result_Set.getInt("ID_Sucursal"));
                    return em;
                }
                return null;
            }
        }
    }

    // 3. CREAR NUEVO EMPLEADO
    public boolean crear(Empleado em) throws Exception {
        String sql = "INSERT INTO Empleados (Nombres, Apellidos, DNI, Cargo, Telefono, Sueldo, ID_Sucursal) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setString(1, em.getNombres());
            prepared_Statement.setString(2, em.getApellidos());
            prepared_Statement.setString(3, em.getDNI());
            prepared_Statement.setString(4, em.getCargo());
            prepared_Statement.setString(5, em.getTelefono());
            prepared_Statement.setDouble(6, em.getSueldo());
            prepared_Statement.setInt(7, em.getID_Sucursal());

            return prepared_Statement.executeUpdate() > 0;
        }
    }

    // 4. ACTUALIZAR EMPLEADO EXISTENTE
    public boolean actualizar(Empleado em) throws Exception {
        String sql = "UPDATE Empleados SET "
                   + "Nombres = ?, Apellidos = ?, DNI = ?, Cargo = ?, "
                   + "Telefono = ?, Sueldo = ?, ID_Sucursal = ? "
                   + "WHERE ID_Empleado = ?";

        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setString(1, em.getNombres());
            prepared_Statement.setString(2, em.getApellidos());
            prepared_Statement.setString(3, em.getDNI());
            prepared_Statement.setString(4, em.getCargo());
            prepared_Statement.setString(5, em.getTelefono());
            prepared_Statement.setDouble(6, em.getSueldo());
            prepared_Statement.setInt(7, em.getID_Sucursal());
            prepared_Statement.setInt(8, em.getID_Empleado());

            return prepared_Statement.executeUpdate() > 0;
        }
    }
    
        
    // 5. ELIMINAR EMPLEADO POR SU ID
    public boolean eliminar(int idEmpleado) throws Exception {
        String sql = "DELETE FROM Empleados WHERE ID_Empleado = ?";

        try (Connection conexion = new CConexion().establecerConexion();
             PreparedStatement prepared_Statement = conexion.prepareStatement(sql)) {

            prepared_Statement.setInt(1, idEmpleado);
            return prepared_Statement.executeUpdate() > 0;
        }
    }
}
