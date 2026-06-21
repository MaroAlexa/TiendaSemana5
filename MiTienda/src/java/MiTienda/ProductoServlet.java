/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package MiTienda;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class ProductoServlet extends HttpServlet {

@Override
protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    String idParam = request.getParameter("idTipo");

    int idTipo = 0;

    if (idParam != null) {
        idTipo = Integer.parseInt(idParam);
    }

    ProductoDAO dao = new ProductoDAO();

    List<Producto> productosList = dao.getProductosPorCategoria(idTipo);

    request.setAttribute("listProductos", productosList);

    request.getRequestDispatcher("tienda.jsp").forward(request, response);
    }
}