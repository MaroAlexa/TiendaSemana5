<%-- 
    Document   : tienda
    Created on : 13 jun 2026, 5:18:46 p. m.
    Author     : Jessica
--%>

<%@page import="java.util.List"%>
<%@page import="MiTienda.Producto"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
        <!DOCTYPE html>
        <head>
            <meta charset="UTF-8">
            <title>Productos JSP</title>

            <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet">
        </head>
        <body>

        <nav class="navbar bg-primary" data-bs-theme="dark">
            <div class="container-fluid">
                <span class="navbar-brand text-white">
                    Mi Tienda
                </span>
            </div>
        </nav>

        <div class="container mt-4">

        <%
            List<Producto> listProductos =
                (List<Producto>) request.getAttribute("listProductos");
        %>

        <% if (listProductos == null || listProductos.isEmpty()) { %>


            <div class="text-center mt-5">
                <h1>Bienvenido a la tienda</h1>
                <p class="text-muted">Selecciona una categoría para ver productos</p>

                <a href="TipoProductosServlet" class="btn btn-primary mt-3">
                    Ver categorías
                </a>
            </div>

        <% } else { %>


            <h2 class="mb-4">Productos disponibles</h2>

            <table class="table table-hover table-bordered">
                <thead class="table-primary">
                    <tr>
                        <th>ID</th>
                        <th>Nombre</th>
                        <th>Precio</th>
                        <th>Stock</th>
                    </tr>
                </thead>

                <tbody>
                    <% for (Producto p : listProductos) { %>
                    <tr>
                        <td><%=p.getProductID()%></td>
                        <td><%=p.getNombre()%></td>
                        <td><%=p.getPrecio()%></td>
                        <td><%=p.getStock()%></td>
                    </tr>
                    <% } %>
                </tbody>
            </table>

            <a href="TipoProductosServlet" class="btn btn-secondary">
                Volver a categorías
            </a>

        <% } %>

        </div>

        </body>
        </html>