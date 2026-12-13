package com.jdbc.dao;

import com.jdbc.model.Libro;

import javax.swing.plaf.nimbus.State;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author manana
 **/

public class ConnectDB {
    private final String URL = "jdbc:sqlite:biblioteca.db"; // No hace falta la ruta absoluta, ya que está ubicada en la raíz.

    public Connection connect() throws SQLException {
        Connection conn = DriverManager.getConnection(URL);

        System.out.println("Conexión establecida.");

        return conn;
    }

    public boolean createLibro(Connection conn, int disponible,
                               int anio, String titulo, String autor) throws SQLException {

        int count = 0;

        try(Statement st = conn.createStatement()){ // Statement nos permite hacer consultas en la BBDD.
            String sql = "INSERT INTO libros (titulo, autor, disponible, anio)" +
                    "VALUES (" + st.enquoteLiteral(titulo) + "," + st.enquoteLiteral(autor) + ","
                    + st.enquoteLiteral(String.valueOf(disponible)) + ","
                    + st.enquoteLiteral(String.valueOf(anio)) + ")";
            // enquoteLiteral sirve para pasar el valor literal, nos quitamos problemas al escribir en SQL o inyecciones maliciosas.

            count = st.executeUpdate(sql);

            System.out.println("Número de líneas afectadas: " + count + ".");
        }

        return count > 0;
    }

    public boolean createPrestamo(Connection conn, int libroId, String lector,
                                  String fecha, int devuelto) throws SQLException {

        int count = 0;

        String sql = """
                INSERT INTO prestamos (libro_id, lector, fecha, devuelto)
                VALUES (?,?,?,?)"""; //Esto es más seguro para evitar inyecciones.

        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, libroId); // La contabilidad en SQL empieza en 1.
            ps.setString(2, lector);
            ps.setString(3, fecha);
            ps.setInt(4, devuelto);

            count = ps.executeUpdate();
        }

        return count > 0;
    }

    public List<Libro> readAllLibros(Connection conn) throws SQLException {

        List<Libro> libros = new ArrayList<>();

        try(Statement st = conn.createStatement()){
            ResultSet rs = st.executeQuery("SELECT * FROM libros");
            while (rs.next()){
                Libro lib = new Libro(rs.getInt(1),
                        rs.getString("titulo"),
                        rs.getString(3),
                        rs.getInt("anio"),
                        rs.getInt("disponible"));
                libros.add(lib);
            }
        }
        return libros;
    }

    public Libro findLibro(Connection conn, int id) throws SQLException {
        String sql = "SELECT * FROM libros WHERE id = ?";

        Libro libro = null;

        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setObject(1, id, Types.INTEGER); //o ps.SetInt en este caso
            ResultSet rs = ps.executeQuery();

            libro = new Libro(rs.getInt(1),
                    rs.getString("titulo"),
                    rs.getString(3),
                    rs.getInt("anio"),
                    rs.getInt("disponible"));
        }
        return libro;
    }
}
