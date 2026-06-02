package main.java.examen.ara.andres.beans;

import java.util.Date;


public class Muestras_Forenses {
    private int id;
    private String Nombre;
    private String Tipo_Muestra;
    private Date Fecha_Recogida;
    private double temperaturaMaxima;
    private String autorExamen;

    public Muestras_Forenses() {
    }

    public Muestras_Forenses(String Nombre, String Tipo_Muestra, Date Fecha_Recogida, double temperaturaMaxima) {
        this.Nombre = Nombre;
        this.Tipo_Muestra = Tipo_Muestra;
        this.Fecha_Recogida = Fecha_Recogida;
        this.temperaturaMaxima = temperaturaMaxima;
        this.autorExamen = "ALBERTO_HERNANDEZ_DAM2";
    }

    public Muestras_Forenses(int id, String Nombre, String Tipo_Muestra, Date Fecha_Recogida, double temperaturaMaxima, String autorExamen) {
        this.id = id;
        this.Nombre = Nombre;
        this.Tipo_Muestra = Tipo_Muestra;
        this.Fecha_Recogida = Fecha_Recogida;
        this.temperaturaMaxima = temperaturaMaxima;
        this.autorExamen = autorExamen;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getTipo_Muestra() {
        return Tipo_Muestra;
    }

    public void setTipo_Muestra(String Tipo_Muestra) {
        this.Tipo_Muestra = Tipo_Muestra;
    }

    public Date getFecha_Recogida() {
        return Fecha_Recogida;
    }

    public void setFecha_Recogida(Date Fecha_Recogida) {
        this.Fecha_Recogida = Fecha_Recogida;
    }

    public double getTemperaturaMaxima() {
        return temperaturaMaxima;
    }

    public void setTemperaturaMaxima(double temperaturaMaxima) {
        this.temperaturaMaxima = temperaturaMaxima;
    }

    public String getAutorExamen() {
        return autorExamen;
    }

    public void setAutorExamen(String autorExamen) {
        this.autorExamen = autorExamen;
    }

    @Override
    public String toString() {
        return "Muestras_Forenses{" +
                "id=" + id +
                ", Nombre='" + Nombre + '\''  +
                ", Tipo_Muestra='" + Tipo_Muestra + '\'' +
                ", Fecha_Recogida=" + Fecha_Recogida +
                ", temperaturaMaxima=" + temperaturaMaxima +
                ", autorExamen='" + autorExamen + '\'' +
                '}';
    }
}
