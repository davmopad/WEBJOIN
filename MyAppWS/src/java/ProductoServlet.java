/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author davmo
 */
@WebServlet(urlPatterns = {"/ProductoServlet"})
public class ProductoServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("id_usuario") == null) {
            response.sendRedirect("index.jsp");
            return;
        }
        List<String[]> listaProductos = new ArrayList<>();
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mi_app", "root", "admin$1234");
            
            String sql = "SELECT p.nombre_producto, p.precio, u.nombre AS creador " +
                         "FROM productos p JOIN usuarios u ON p.id_usuario = u.id_usuario";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while (rs.next()) {
                String[] producto = {
                    rs.getString("nombre_producto"),
                    rs.getString("precio"),
                    rs.getString("creador")
                };
                listaProductos.add(producto);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        request.setAttribute("productos", listaProductos);
        request.getRequestDispatcher("productos.jsp").forward(request, response);
    }
}