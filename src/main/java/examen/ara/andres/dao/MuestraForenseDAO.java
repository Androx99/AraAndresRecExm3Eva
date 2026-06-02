package examen.ara.andres.dao;

import examen.ara.andres.beans.Muestras_Forenses;
import java.util.ArrayList;


public interface MuestraForenseDAO extends DAO<Muestras_Forenses> {
    
    ArrayList<Muestras_Forenses> findActivosConAgenciaYDetalle();
    ArrayList<Muestras_Forenses> findByAgencia(int agenciaId);

    Muestras_Forenses findConDetalle(int id);
}
