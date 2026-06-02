/*
=========================================
AUTOR: Ara Andrés
GRUPO: DAM2
EXAMEN JDBC AWS RDS
FECHA: 28/05/2026
=========================================
*/
package examen.ara.andres.dao;

import examen.ara.andres.motores.MotorSQL;
import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Base abstracta para los Data Access Objects.
 * Centraliza la conexión física a base de datos y provee un motor de actualización dinámica (Bloque 7).
 * Refactorización: Se eliminaron todas las dependencias y métodos específicos de otras entidades (Bloque 8).
 * @param <T> Tipo del Bean gestionado.
 */
public abstract class AbstractDAO<T> implements DAO<T> {
    protected MotorSQL motorSQL;

    public AbstractDAO(MotorSQL motorSQL) {
        this.motorSQL = motorSQL;
    }

    protected void printError(Exception e) {
        System.out.println("[DAO ERROR]: " + e.getMessage());
        e.printStackTrace();
    }

    /**
     * MOTOR DE ACTUALIZACIÓN DINÁMICA (Bloque 7 - DYNAMIC_UPDATE_ENGINE)
     * Utiliza reflexión de Java para analizar el objeto, identificar qué campos tienen
     * valores modificados (no nulos/por defecto), construir la sentencia SQL SET dinámica y ejecutarla.
     *
     * @param tableName Nombre de la tabla física en base de datos.
     * @param id Clave primaria del registro a actualizar.
     * @param object Objeto con los nuevos valores.
     * @return Cantidad de filas afectadas.
     */
    public int dynamicUpdate(String tableName, int id, T object) {
        if (object == null) return 0;

        int rows = 0;
        try {
            Class<?> clazz = object.getClass();
            Field[] fields = clazz.getDeclaredFields();

            List<String> setClauses = new ArrayList<>();
            List<Object> values = new ArrayList<>();

            for (Field field : fields) {
                field.setAccessible(true);
                String fieldName = field.getName();

                // Ignoramos campos autoincrementales, el autor de examen (es estático/auditoría) y relaciones 1:1 inversas
                if (fieldName.equals("id") || fieldName.equals("autorExamen") || fieldName.equals("detalle")) {
                    continue;
                }

                Object value = field.get(object);

                // Solo incluimos en el UPDATE campos que se hayan especificado
                if (value == null) {
                    continue;
                }

                // Si es un tipo primitivo numérico y tiene valor por defecto (ej: 0.0), decidimos si actualizarlo
                // Para este examen, si es double/int lo incluimos, a menos que queramos omitir valores por defecto.
                // En este caso, tratamos asociaciones especiales.
                String columnName;
                Object dbValue = value;

                if (fieldName.equals("agencia")) {
                    // Asociación 1:N -> Extraemos el ID de la agencia
                    columnName = "agencia_id";
                    // Obtenemos el ID de la Agencia mediante reflexión o casting
                    Class<?> agenciaClazz = value.getClass();
                    Field agenciaIdField = agenciaClazz.getDeclaredField("id");
                    agenciaIdField.setAccessible(true);
                    int agenciaId = (int) agenciaIdField.get(value);
                    
                    if (agenciaId <= 0) {
                        continue; // No se ha especificado agencia válida
                    }
                    dbValue = agenciaId;
                } else {
                    // Conversión CamelCase a SnakeCase
                    columnName = fieldName.replaceAll("([a-z])([A-Z])", "$1_$2").toUpperCase();
                }

                setClauses.add(columnName + " = ?");
                
                // Conversión de tipos temporales si es necesario
                if (dbValue instanceof LocalDate) {
                    dbValue = java.sql.Date.valueOf((LocalDate) dbValue);
                }
                
                values.add(dbValue);
            }

            if (setClauses.isEmpty()) {
                System.out.println("[DYNAMIC UPDATE] No hay campos para actualizar.");
                return 0;
            }

            // Construir la consulta SQL SET dinámica
            String sql = "UPDATE " + tableName + " SET " + String.join(", ", setClauses) + " WHERE ID = ?";
            
            System.out.println("[DYNAMIC UPDATE ENGINE SQL]: " + sql);
            System.out.print("[DYNAMIC UPDATE ENGINE BINDINGS]: ");
            for (Object val : values) {
                System.out.print(val + " (" + val.getClass().getSimpleName() + "), ");
            }
            System.out.println("ID = " + id);

            // Conectar y preparar
            motorSQL.connect();
            motorSQL.prepare(sql);

            // Enlazar parámetros dinámicamente
            int paramIndex = 1;
            for (Object val : values) {
                motorSQL.getPs().setObject(paramIndex++, val);
            }
            // Cláusula WHERE ID = ?
            motorSQL.getPs().setInt(paramIndex, id);

            rows = motorSQL.executeUpdate();
            System.out.println("[DYNAMIC UPDATE ENGINE] Filas modificadas con éxito: " + rows);

        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return rows;
    }
}
