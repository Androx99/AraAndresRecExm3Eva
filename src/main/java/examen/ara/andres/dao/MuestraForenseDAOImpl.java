/*
=========================================
AUTOR: Ara Andrés
GRUPO: DAM2
EXAMEN JDBC AWS RDS
FECHA: 28/05/2026
=========================================
*/


package examen.ara.andres.dao;

import examen.ara.andres.beans.Centro_Forense;
import examen.ara.andres.beans.Informes_Foreneses;
import examen.ara.andres.beans.Muestras_Forenses;
import examen.ara.andres.motores.MotorSQL;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;


public class MuestraForenseDAOImpl extends AbstractDAO<Muestras_Forenses> implements MuestraForenseDAO {

    private static final String SQL_INSERT_MUESTRA_FORENSE =
            "INSERT INTO MUESTRAS_FORENSES (NOMBRE, DESCRIPCION, FECHA_RECOPILACION, AGENCIA_ID) " +
            "VALUES (?, ?, ?, ?)";
     private static final String SQL_INSERT_INFORMES_FORENSES =
            "INSERT INTO INFORMES_FORENSES (ADN_POSITIVO, FECHA_RECOGIDA, ESTADO_CUSTODIA, MUESTRA_ID) " +
            "VALUES (?, ?, ?, ?)";
    private static final String SQL_UPDATE_MUESTRA_FORENSE =
            "UPDATE MUESTRAS_FORENSES SET NOMBRE = ?, DESCRIPCION = ?, FECHA_RECOPILACION = ?, AGENCIA_ID = ? " +
            "WHERE ID = ?";
    private static final String SQL_UPDATE_INFORMES_FORENSES =
            "UPDATE INFORMES_FORENSES SET ADN_POSITIVO = ?, FECHA_RECOGIDA = ?, ESTADO_CUSTODIA = ? " +
            "WHERE FK_MUESTRA_ID = ?";
    private static final String SQL_DELETE_MUESTRA_FORENSE =
            "DELETE FROM MUESTRAS_FORENSES WHERE ID = ?";
    private static final String SQL_SELECT_MUESTRA_FORENSE =
            "SELECT " +
            "CENTROS_FORENSES.ID, " +
            "CENTROS_FORENSES.NOMBRE, " +
            "CENTROS_FORENSES.PAIS, " +
            "CENTROS_FORENSES.NIVEL_SEGURIDAD, " +
            "CENTROS_FORENSES.AUTOR_EXAMEN, " +
            "MUESTRAS_FORENSES.ID, " +
            "MUESTRAS_FORENSES.NOMBRE, " +
            "MUESTRAS_FORENSES.TIPO_MUESTRA, " +
            "MUESTRAS_FORENSES.FECHA_RECOGIDA, " +
            "MUESTRAS_FORENSES.ESTADO_CUSTODIA, " +
            "MUESTRAS_FORENSES.CENTRO_FORENSE_ID, " +
            "MUESTRAS_FORENSES.AUTOR_EXAMEN, " +
            "INFORMES_FORENSES.ID, " +
            "INFORMES_FORENSES.ADN_POSTIVO, " +
            "INFORMES_FORENSES.NIVEL_RIESGO, " +
            "INFORMES_FORENSES.CONCLUSION, " +
            "INFORMES_FORENSES.FK_MUESTRA_ID, " +
            "INFORMES_FORENSES.AUTOR_EXAMEN " +
            "FROM CENTROS_FORENSES " +
            "INNER JOIN MUESTRAS_FORENSES ON CENTROS_FORENSES.ID = MUESTRAS_FORENSES.CENTRO_FORENSE_ID " +
            "LEFT JOIN INFORMES_FORENSES ON MUESTRAS_FORENSES.ID = INFORMES_FORENSES.FK_MUESTRA_ID " +
            "ORDER BY CENTROS_FORENSES.ID, MUESTRAS_FORENSES.ID";
    public MuestraForenseDAOImpl(MotorSQL motor) {
        super(motor); 

    public void add(MuestraForense objeto) {
        try {
            motorSQL.connect();
            
            motorSQL.prepare(SQL_INSERT_MUESTRA_FORENSE, Statement.RETURN_GENERATED_KEYS);
            
            motorSQL.getPs().setString(1, objeto.getNombre());
            motorSQL.getPs().setString(2, objeto.getDescripcion()); 
            motorSQL.getPs().setDate(3, java.sql.Date.valueOf(objeto.getFechaRecopilacion()));
            motorSQL.getPs().setInt(4, objeto.getAgencia().getId());

            int rowsSatelite = motorSQL.executeUpdate();
            System.out.println("[MuestraForenseDAO.add] Muestra forense insertada. Filas: " + rowsSatelite);

            ResultSet rsKeys = motorSQL.getPs().getGeneratedKeys();
            int generatedId = -1;
            if (rsKeys.next()) {
                generatedId = rsKeys.getInt(1);
                objeto.setId(generatedId);
            }
            if (generatedId != -1 && objeto.getDetalle() != null) {
                motorSQL.prepare(SQL_INSERT_INFORMES_FORENSES);
                InformeForense d = objeto.getDetalle();
                
                motorSQL.getPs().setBoolean(1, d.isAdnPositivo());
                motorSQL.getPs().setDate(2, java.sql.Date.valueOf(d.getFechaRecogida()));
                motorSQL.getPs().setString(3, d.getEstadoCustodia());
                motorSQL.getPs().setInt(4, generatedId);

                int rowsDetalle = motorSQL.executeUpdate();
                System.out.println("[MuestraForenseDAO.add] Detalle de muestra forense insertado. Filas: " + rowsDetalle);
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
    }
    public void update(int id, MuestraForense objeto) {
        try {
            motorSQL.connect();
            
            // 1. Actualizar tabla principal MUESTRAS_FORENSES
            motorSQL.prepare(SQL_UPDATE_MUESTRA_FORENSE);
            motorSQL.getPs().setString(1, objeto.getNombre());
            motorSQL.getPs().setString(2, objeto.getDescripcion());
            motorSQL.getPs().setDate(3, java.sql.Date.valueOf(objeto.getFechaRecopilacion()));
            motorSQL.getPs().setInt(4, objeto.getAgencia().getId());
            motorSQL.getPs().setInt(5, id);
            int rowsSat = motorSQL.executeUpdate();
            System.out.println("[MuestraForenseDAO.update] Muestra forense actualizada. Filas: " + rowsSat);

            // 2. Actualizar o insertar el detalle 1:1
            if (objeto.getDetalle() != null) {
                // Comprobamos primero si ya existe un detalle para esta muestra
                motorSQL.prepare("SELECT ID FROM DETALLE_MUESTRA_FORENSE WHERE FK_MUESTRA_ID = ?");
                motorSQL.getPs().setInt(1, id);
                ResultSet rs = motorSQL.executeQuery();
                boolean existeDetalle = rs.next();

                if (existeDetalle) {
                    motorSQL.prepare(SQL_UPDATE_INFORMES_FORENSES);
                    InformeForense d = objeto.getDetalle();
                    motorSQL.getPs().setBoolean(1, d.isAdnPositivo());
                    motorSQL.getPs().setDate(2, java.sql.Date.valueOf(d.getFechaRecogida()));
                    motorSQL.getPs().setString(3, d.getEstadoCustodia());   
                    motorSQL.getPs().setInt(4, id);
                    motorSQL.executeUpdate();
                    System.out.println("[MuestraForenseDAO.update] Detalle de la muestra forense actualizado.");
                } else {
                    motorSQL.prepare(SQL_INSERT_INFORMES_FORENSES);
                    InformeForense d = objeto.getDetalle();
                    motorSQL.getPs().setBoolean(1, d.isAdnPositivo());
                    motorSQL.getPs().setDate(2, java.sql.Date.valueOf(d.getFechaRecogida()));
                    motorSQL.getPs().setString(3, d.getEstadoCustodia());
                    motorSQL.getPs().setInt(4, id); 
                    motorSQL.executeUpdate();
                    System.out.println("[MuestraForenseDAO.update] Detalle de la muestra forense creado (no existía).");
                }
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
    }
    public void delete(int id) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_DELETE_MUESTRA_FORENSE);
            motorSQL.getPs().setInt(1, id);
            int rows = motorSQL.executeUpdate();
            System.out.println("[MuestraForenseDAO.delete] Muestra forense y detalles eliminados (cascada). Filas: " + rows);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
    }
    @Override
    public MuestraForense find(int id) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND_MUESTRA_FORENSE);
            motorSQL.getPs().setInt(1, id);
            ResultSet rs = motorSQL.executeQuery();
            if (rs.next()) {
                MuestraForense muestra = new MuestraForense();
                muestra.setId(rs.getInt("ID"));
                muestra.setNombre(rs.getString("NOMBRE"));
                muestra.setDescripcion(rs.getString("DESCRIPCION"));
                muestra.setFechaRecopilacion(rs.getDate("FECHA_RECOGIDA").toLocalDate());
                // Establecer la agencia si es necesario
                return muestra;
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return null;
    }
     @Override
    public ArrayList<MuestraForense> findAll() {
        ArrayList<MuestraForense> muestras = new ArrayList<>();
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_SELECT_ALL_MUESTRA_FORENSE);
            ResultSet rs = motorSQL.executeQuery();
            while (rs.next()) {
                MuestraForense muestra = new MuestraForense();
                muestra.setId(rs.getInt("ID"));
                muestra.setNombre(rs.getString("NOMBRE"));
                muestra.setDescripcion(rs.getString("DESCRIPCION"));
                muestra.setFechaRecopilacion(rs.getDate("FECHA_RECOGIDA").toLocalDate());
                // Establecer la agencia si es necesario
                muestras.add(muestra);
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return muestras;
    }
    @Override
    public ArrayList<MuestraForense> findMuestrasConInformes() {
        ArrayList<MuestraForense> lista = new ArrayList<>();
        try {
            motorSQL.connect();
            String sql = SQL_SELECT_MUESTRA_FORENSE + " WHERE MUESTRAS_FORENSES.ESTADO_CUSTODIA = TRUE AND AGENCIA_ID IS NOT NULL";
            motorSQL.prepare(sql);

            ResultSet rs = motorSQL.executeQuery();
            while (rs.next()) {
                lista.add(mapMuestraForenseConRelaciones(rs));
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return lista;
    }
    @Override
    public ArrayList<MuestraForense> findByCentro(int centroId) {
        ArrayList<MuestraForense> lista = new ArrayList<>();
        try {
            motorSQL.connect();
            String sql = SQL_SELECT_MUESTRA_FORENSE + " WHERE MUESTRAS_FORENSES.CENTRO_FORENSE_ID = ?";
            motorSQL.prepare(sql);
            motorSQL.getPs().setInt(1, centroId);

            ResultSet rs = motorSQL.executeQuery();
            while (rs.next()) {
                lista.add(mapMuestraForenseConRelaciones(rs));
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return lista;
    }
    @Override
    public MuestraForense findConDetalle(int id) {
        MuestraForense muestra = null;
        try {
            motorSQL.connect();
            String sql = SQL_SELECT_MUESTRA_FORENSE + " WHERE MUESTRAS_FORENSES.ID = ?";
            motorSQL.prepare(sql);
            motorSQL.getPs().setInt(1, id);

            ResultSet rs = motorSQL.executeQuery();
            if (rs.next()) {
                muestra = mapMuestraForenseConRelaciones(rs);
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return muestra;
    }
}


