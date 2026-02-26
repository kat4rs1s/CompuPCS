/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Franklin
 */
public class Inventario {
    private int ID_Inventario;
    private int ID_Sucursal;
    private int ID_Producto;
    private int Stock;

    public Inventario() {
    }

    public int getID_Inventario() {
        return ID_Inventario;
    }

    public void setID_Inventario(int ID_Inventario) {
        this.ID_Inventario = ID_Inventario;
    }

    public int getID_Sucursal() {
        return ID_Sucursal;
    }

    public void setID_Sucursal(int ID_Sucursal) {
        this.ID_Sucursal = ID_Sucursal;
    }

    public int getID_Producto() {
        return ID_Producto;
    }

    public void setID_Producto(int ID_Producto) {
        this.ID_Producto = ID_Producto;
    }

    public int getStock() {
        return Stock;
    }

    public void setStock(int Stock) {
        this.Stock = Stock;
    }
    
    
}
