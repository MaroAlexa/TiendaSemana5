/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package TipoProductos;


import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class TipoProductosServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        TipoProductosDAO dao = new TipoProductosDAO();
        List<TipoProductos> TipoProductList = dao.getAll();
        request.setAttribute("TipoProductList", TipoProductList);
        request.getRequestDispatcher("TipoProductos.jsp").forward(request, response);
    }

   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        TipoProductos tipoProducto = new TipoProductos();

        tipoProducto.setCategoria(request.getParameter("categoria"));

        TipoProductosDAO dao = new TipoProductosDAO();
        dao.saveTipoProducto(tipoProducto);

        response.sendRedirect("TipoProductosServlet");
    }
}