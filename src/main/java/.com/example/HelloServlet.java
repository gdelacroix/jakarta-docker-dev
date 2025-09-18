package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

public class HelloServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");

        try {
            // Force le chargement du driver JDBC
            Class.forName("org.postgresql.Driver");
            resp.getWriter().write("<p>Driver PostgreSQL chargé correctement !</p>");
        } catch (ClassNotFoundException e) {
            resp.getWriter().write("<p>Driver non trouvé !</p>");
            e.printStackTrace(resp.getWriter());
            return;
        }

        try (Connection conn = DriverManager.getConnection(
                "jdbc:postgresql://db:5432/testdb", "postgres", "postgres")) {

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT name, email FROM users");
            resp.getWriter().write("<h1>Liste des utilisateurs</h1>");
            while (rs.next()) {
                resp.getWriter().write(
                        rs.getString("name") + " - " + rs.getString("email") + "<br>"
                );
            }
        } catch (SQLException e) {
            resp.getWriter().write("Erreur DB: " + e.getMessage());
            e.printStackTrace(resp.getWriter());
        }
    }
}