package modelo;

public class Empleado {
    private int ID_Empleado;        // PRIMARY KEY IDENTITY
    private String Nombres;         // NVARCHAR(50) NOT NULL
    private String Apellidos;       // NVARCHAR(50) NOT NULL
    private String DNI;             // VARCHAR(8) UNIQUE NOT NULL
    private String Cargo;           // NVARCHAR(50)
    private String Telefono;        // VARCHAR(15)
    private double Sueldo;          // DECIMAL(10,2) NOT NULL
    private int ID_Sucursal;        // FK relacionada a otra tabla

    public Empleado() {
    }
   
    public int getID_Empleado() {
        return ID_Empleado;
    }

    public void setID_Empleado(int ID_Empleado) {
        this.ID_Empleado = ID_Empleado;
    }

    public String getNombres() {
        return Nombres;
    }

    public void setNombres(String Nombres) {
        this.Nombres = Nombres;
    }

    public String getApellidos() {
        return Apellidos;
    }

    public void setApellidos(String Apellidos) {
        this.Apellidos = Apellidos;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    public String getCargo() {
        return Cargo;
    }

    public void setCargo(String Cargo) {
        this.Cargo = Cargo;
    }

    public String getTelefono() {
        return Telefono;
    }

    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }

    public double getSueldo() {
        return Sueldo;
    }

    public void setSueldo(double Sueldo) {
        this.Sueldo = Sueldo;
    }

    public int getID_Sucursal() {
        return ID_Sucursal;
    }

    public void setID_Sucursal(int ID_Sucursal) {
        this.ID_Sucursal = ID_Sucursal;
    }
}
