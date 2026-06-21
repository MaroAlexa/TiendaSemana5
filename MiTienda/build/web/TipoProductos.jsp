<%-- 
    Document   : TipoProductos
    Created on : 20 jun 2026, 5:26:32 p. m.
    Author     : Jessica
--%>

<%@page import="TipoProductos.TipoProductos"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>

    <%
        List<TipoProductos> tipoProductList =
            (List<TipoProductos>) request.getAttribute("TipoProductList");
    %>

    <!-- NAVBAR -->
    <nav class="navbar bg-primary" data-bs-theme="dark">
        <div class="container-fluid">
            <a class="navbar-brand" href="ProductoServlet">
                Mi Tienda - Categorías
            </a>
        </div>
    </nav>

    <!-- CONTENIDO -->
    <div class="container" style="margin-top:20px">

        <div class="row row-cols-1 row-cols-md-3 g-4">

            <% for (TipoProductos tipo : tipoProductList) { %>

            <div class="col d-flex align-items-stretch">

                <div class="card h-100 w-100 shadow-sm">

                    <img src="<%=tipo.getFoto()%>"
                         class="card-img-top"
                         alt="<%=tipo.getCategoria()%>"
                         style="height: 200px; object-fit: cover;">

                    <div class="card-body d-flex flex-column">

                        <h5 class="card-title">
                            <%=tipo.getCategoria()%>
                        </h5>

                        <p class="card-text flex-grow-1 text-muted">
                            Explora la sección de <%=tipo.getCategoria()%>
                        </p>

                        <!-- BOTÓN CORRECTO -->
                        <a href="ProductoServlet?idTipo=<%=tipo.getId()%>"
                           class="btn btn-primary mt-auto">
                            Ver productos
                        </a>

                    </div>

                </div>

            </div>

            <% } %>

        </div>

    </div>

    </body>
    </html>