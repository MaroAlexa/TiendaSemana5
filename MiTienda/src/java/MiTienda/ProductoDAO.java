/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MiTienda;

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
public class ProductoDAO {
    public List<Producto> getProductosPorCategoria(int idTipo) {
        try {
                List<Producto> productoList = new ArrayList<>();

                Database db = new Database();

                PreparedStatement pstmt =
                    db.getConnection().prepareStatement(
                        "SELECT * FROM Productos WHERE id_categoria = ?"
                    );

                pstmt.setInt(1, idTipo);

                ResultSet rs = pstmt.executeQuery();

                while (rs.next()) {

                    Producto producto = new Producto();

                    producto.setProductID(rs.getInt("id"));
                    producto.setNombre(rs.getString("nombre"));
                    producto.setPrecio(rs.getDouble("precio"));
                    producto.setStock(rs.getInt("stock"));
                    producto.setId_tipo(rs.getInt("id_categoria"));

                    productoList.add(producto);
                }

                return productoList;

            } catch (SQLException ex) {
                return null;
            }
    }
}
        