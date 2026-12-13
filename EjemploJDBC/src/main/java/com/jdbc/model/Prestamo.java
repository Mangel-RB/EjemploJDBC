package com.jdbc.model;

/**
 * @author manana
 **/

public class Prestamo {
    private int id, libro_id, devuelto;
    private String lector, fecha;

    public Prestamo(int id, int libro_id, int devuelto, String lector, String fecha) {
        this.id = id;
        this.libro_id = libro_id;
        this.devuelto = devuelto;
        this.lector = lector;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getLibro_id() {
        return libro_id;
    }

    public void setLibro_id(int libro_id) {
        this.libro_id = libro_id;
    }

    public int getDevuelto() {
        return devuelto;
    }

    public void setDevuelto(int devuelto) {
        this.devuelto = devuelto;
    }

    public String getLector() {
        return lector;
    }

    public void setLector(String lector) {
        this.lector = lector;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Prestamo{" +
                "id=" + id +
                ", libro_id=" + libro_id +
                ", devuelto=" + devuelto +
                ", lector='" + lector + '\'' +
                ", fecha='" + fecha + '\'' +
                '}';
    }
}
