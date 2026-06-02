/*
=========================================
AUTOR: Ara Andrés
GRUPO: DAM2
EXAMEN JDBC AWS RDS
FECHA: 28/05/2026
=========================================
*/
package examen.ara.andres.beans;

import java.util.Date;

/**
 * Representa la entidad Satelite.
 * Mapea directamente a la tabla SATELITES, modelando asociaciones complejas en vez de IDs relacionales.
 * Autor: ALBERTO_HERNANDEZ_DAM2
 */
public class Informes_Foreneses {
    private int id;
    private Boolean adn_positivo;
    private Date fecha_recogida;
    private String estado_custodia;
    private String autorExamen;

    public Informes_Foreneses() {
    }

    /**
     * Constructor sin ID y sin autor (ideal para inserciones iniciales).
     */
    public Informes_Foreneses  (Boolean adn_positivo, Date fecha_recogida, String estado_custodia) {
        this.adn_positivo = adn_positivo;
        this.fecha_recogida = fecha_recogida;
        this.estado_custodia = estado_custodia;
    }

    /**
     * Constructor completo.
     */
    public Informes_Foreneses(int id, Boolean adn_positivo, Date fecha_recogida, String estado_custodia, String autorExamen) {
        this.id = id;
        this.adn_positivo = adn_positivo;
        this.fecha_recogida = fecha_recogida;
        this.estado_custodia = estado_custodia;
        this.autorExamen = autorExamen;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Boolean getAdn_positivo() {
        return adn_positivo;
    }

    public void setAdn_positivo(Boolean adn_positivo) {
        this.adn_positivo = adn_positivo;
    }

    public Date getFecha_recogida() {
        return fecha_recogida;
    }

    public void setFecha_recogida(Date fecha_recogida) {
        this.fecha_recogida = fecha_recogida;
    }

    public String getEstado_custodia() {
        return estado_custodia;
    }

    public void setEstado_custodia(String estado_custodia) {
        this.estado_custodia = estado_custodia; 
    }

    public String getAutorExamen() {
        return autorExamen;
    }

    public void setAutorExamen(String autorExamen) {
        this.autorExamen = autorExamen;
    }

    @Override
    public String toString() {
        return "Informes_Foreneses{" +
                "id=" + id +
                ", adn_positivo=" + adn_positivo +
                ", fecha_recogida=" + fecha_recogida +
                ", estado_custodia='" + estado_custodia + '\'' +
                ", autorExamen='" + autorExamen + '\'' +
                '}';
    }
}
