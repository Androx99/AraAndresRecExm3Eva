/*
=========================================
AUTOR: Ara Andrés
GRUPO: DAM2
EXAMEN JDBC AWS RDS
FECHA: 28/05/2026
=========================================
*/



package examen.ara.andres.beans;

import java.time.LocalDate;


public class Centro_Forense {
    private int id;
    private String nombre;
    private String pais;
    private LocalDate fechaFundacion;
    private String autorExamen;


    public Centro_Forense() {
    }

    public Centro_Forense(String nombre, String pais, LocalDate fechaFundacion) {
        this.nombre = nombre;
        this.pais = pais;
        this.fechaFundacion = fechaFundacion;
        this.autorExamen = "Ara Andrés";
    }

    public Centro_Forense (int id, String nombre, String pais, LocalDate fechaFundacion, String autorExamen) {
        this.id = id;
        this.nombre = nombre;
        this.pais = pais;
        this.fechaFundacion = fechaFundacion;
        this.autorExamen = autorExamen;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public LocalDate getFechaFundacion() {
        return fechaFundacion;
    }

    public void setFechaFundacion(LocalDate fechaFundacion) {
        this.fechaFundacion = fechaFundacion;
    }

    public String getAutorExamen() {
        return autorExamen;
    }

    public void setAutorExamen(String autorExamen) {
        this.autorExamen = autorExamen;
    }

    @Override
    public String toString() {
        return "Centro_Forense{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", pais='" + pais + '\'' +
                ", fechaFundacion=" + fechaFundacion +
                ", autorExamen='" + autorExamen + '\'' +
                '}';
    }
}
