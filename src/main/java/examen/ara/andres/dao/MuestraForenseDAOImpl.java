package examen.ara.andres.dao;

import examen.ara.andres.beans.Agencia;
import examen.ara.andres.beans.DetalleSatelite;
import examen.ara.andres.beans.Satelite;
import examen.ara.andres.motores.MotorSQL;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;


public class MuestraForenseDAOImpl extends AbstractDAO<MuestraForense> implements MuestraForenseDAO {

    private static final String SQL_INSERT_MUESTRA_FORENSE =
            "INSERT INTO MUESTRAS_FORENSES (NOMBRE, DESCRIPCION, FECHA_RECOPILACION, AGENCIA_ID) " +
            "VALUES (?, ?, ?, ?)";
     private static final String SQL_INSERT_INFORMES_FORENSES =
            "INSERT INTO INFORMES_FORENSES (ADN_POSITIVO, FECHA_RECOGIDA, ESTADO_CUSTODIA, MUESTRA_ID) " +
            "VALUES (?, ?, ?, ?)";
    private static
}
