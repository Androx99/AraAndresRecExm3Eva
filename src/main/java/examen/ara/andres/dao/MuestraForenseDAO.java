    /*
=========================================
AUTOR: Ara Andrés
GRUPO: DAM2
EXAMEN JDBC AWS RDS
FECHA: 28/05/2026
=========================================
*/
package examen.ara.andres.dao;

import examen.ara.andres.beans.Muestras_Forenses;
import java.util.ArrayList;


public interface MuestraForenseDAO extends DAO<Muestras_Forenses> {
    
    ArrayList<Muestras_Forenses> findMuestrasConInformes();
    ArrayList<Muestras_Forenses> findByCentro(int centroId);

    Muestras_Forenses findConDetalle(int id);
}
