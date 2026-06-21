/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MiTienda;

/**
 *
 * @author Jessica
 */
public class Producto {
    private int ProductID;
    private String Nombre;
    private double Precio;    
    private int Stock;
    private int id_tipo;
   
    public Producto (int ProductID, String Nombre, double Precio, int Stock, int id_tipo) {
        this.ProductID = ProductID;
        this.Nombre = Nombre;
        this.Precio = Precio;
        this.Stock = Stock;
        this.id_tipo = id_tipo;
    }
    
    public Producto() {
    }
    
    //GETTER´S
    
    public int getProductID() {
        return ProductID;
    }

    public String getNombre() {
        return Nombre;
    }

    public double getPrecio() {
        return Precio;
    }

    public int getStock() {
        return Stock;
    } 
    
    public int getId_tipo() {
        return id_tipo;
    }
    
    //SETTER´S
    
    public void setProductID(int ProductID) {
        this.ProductID= ProductID;
    }    
    
    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }        
    
    public void setPrecio(double Precio) {
        this.Precio = Precio;
    }

    public void setStock(int Stock) {
        this.Stock = Stock;
    }   
    
    public void setId_tipo(int id_tipo) {
        this.id_tipo = id_tipo;
    }
}

