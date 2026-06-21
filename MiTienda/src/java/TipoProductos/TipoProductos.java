/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TipoProductos;


public class TipoProductos {
    private int Id;
    private String Categoria;  
    private String Foto;

    public TipoProductos() {
    }

    public TipoProductos(int Id, String Categoria, String Foto) {
        this.Id = Id;
        this.Categoria = Categoria;
        this.Foto = Foto;
    }

    

    

    public int getId() {
        return Id;
    }

    public String getCategoria() {
        return Categoria;
    }

    public String getFoto() {
        return Foto;
    }
    
    
        public void setId(int Id) {
        this.Id = Id;
    }

    public void setCategoria(String Categoria) {
        this.Categoria = Categoria;
    
    }

    public void setFoto(String Foto) {
    this.Foto = Foto;
    }
    
    
}
