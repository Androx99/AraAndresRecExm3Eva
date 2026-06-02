/*
=========================================
AUTOR: Ara Andrés
GRUPO: DAM2
EXAMEN JDBC AWS RDS
FECHA: 28/05/2026
=========================================
*/package examen.ara.andres.beans;

import java.util.Date;


public class Muestras_Forenses {
    private int id;
    private String Nombre;
    private String Tipo_Muestra;
    private Date Fecha_Recogida;
    private String Estado_Custodia;
    private String autorExamen;
    private Informes_Foreneses informe;
    private Centro_Forense centro;

    public Muestras_Forenses() {
    }

    public Muestras_Forenses(String Nombre, String Tipo_Muestra, Date Fecha_Recogida, String Estado_Custodia) {
        this.Nombre = Nombre;
        this.Tipo_Muestra = Tipo_Muestra;
        this.Fecha_Recogida = Fecha_Recogida;
        this.Estado_Custodia = Estado_Custodia;
        this.autorExamen = "Ara Andrés";
    }

    public Muestras_Forenses(int id, String Nombre, String Tipo_Muestra, Date Fecha_Recogida, String Estado_Custodia, String autorExamen) {
        this.id = id;
        this.Nombre = Nombre;
        this.Tipo_Muestra = Tipo_Muestra;
        this.Fecha_Recogida = Fecha_Recogida;
        this.Estado_Custodia = Estado_Custodia;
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

    public String getEstado_Custodia() {
        return Estado_Custodia;
    }

    public void setEstado_Custodia(String Estado_Custodia) {
        this.Estado_Custodia = Estado_Custodia;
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
                ", Estado_Custodia='" + Estado_Custodia + '\'' +
                ", autorExamen='" + autorExamen + '\'' +
                '}';
    }
}
