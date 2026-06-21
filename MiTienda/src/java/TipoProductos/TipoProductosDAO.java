/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TipoProductos;

import Database.Database;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jessica
 */
public class TipoProductosDAO {
    
    public List<TipoProductos> getAll() {
        try {
            List<TipoProductos> TipoProductList = new ArrayList<>();
            Database db = new Database();
            PreparedStatement pstmt = db.getConnection().prepareStatement("SELECT * FROM TiposProducto;");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                TipoProductos product = new TipoProductos();
                product.setId(rs.getInt("id"));
                product.setCategoria(rs.getString("categoria"));
                product.setFoto(rs.getString("foto"));
                
                TipoProductList.add(product);
            }

            return TipoProductList;

        } catch (SQLException ex) {
            System.getLogger(TipoProductosDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return null;
        }
    }
    
    public void saveTipoProducto(TipoProductos tipoProducto) {
        try {
            Database db = new Database();

            PreparedStatement pstmt =
                    db.getConnection().prepareStatement("INSERT INTO TiposProducto (categoria) VALUES (?);");

            pstmt.setString(1, tipoProducto.getCategoria());
            

            pstmt.executeUpdate();

            db.Close();

        } catch (SQLException ex) {
            System.getLogger(TipoProductosDAO.class.getName())
                    .log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
        
    }



