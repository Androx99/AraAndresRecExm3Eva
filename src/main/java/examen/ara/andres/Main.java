/*
=========================================
AUTOR: Ara Andrés
GRUPO: DAM2
EXAMEN JDBC AWS RDS
FECHA: 28/05/2026
=========================================
*/

package examen.ara.andres;

import examen.ara.andres.beans.Centro_Forense;
import examen.ara.andres.beans.Informes_Foreneses;
import examen.ara.andres.beans.Muestras_Forenses;
import examen.ara.andres.dao.MuestraForenseDAO;
import examen.ara.andres.dao.MuestraForenseDAOImpl;
import examen.ara.andres.motores.MotorFactory;
import examen.ara.andres.motores.MotorSQL;

import java.time.LocalDate;
import java.util.ArrayList;
public class Main {
     public static void main(String[] args) {
    MotorSQL motor = MotorFactory.create(MotorFactory.POSTGRE);

    MuestraForenseDAO muestraForenseDAO = new MuestraForenseDAOImpl(motor);
    try {
        motor.connect();
        if (motor.getConn() == null || motor.getConn().isClosed()) {
            System.out.println("[CRITICO] No se ha podido establecer conexion a la base de datos.");
            System.out.println("[INFO] Asegurese de que el servidor RDS de AWS o BD local este disponible.");
             return;
        }
        System.out.println("[OK] Conexion fisica establecida correctamente.");
    } catch (Exception e) {
        System.out.println("[CRITICO] Error al conectar: " + e.getMessage());
        return;
    } finally {
        motor.close();
    }
    System.out.println("\n--- [TEST 1] ADD MUESTRA FORENSE ---");
    try {
        motor.connect();
        Centro_Forense centro = new Centro_Forense("Centro Forense Central", "España", LocalDate.of(1990, 5, 20));
        Muestras_Forenses muestra = new Muestras_Forenses("Muestra ADN-123", "ADN", new java.util.Date(), "En custodia");
        Informes_Foreneses informe = new Informes_Foreneses(true, LocalDate.now(), "En custodia");
        muestra.setDetalle(informe);
        muestra.setCentro(centro);
        int nuevoId = muestraForenseDAO.add(muestra);
        System.out.println("[TEST 1] Muestra forense añadida con ID: " + nuevoId);
    } catch (Exception e) {
        System.out.println("[ERROR TEST 1] " + e.getMessage());
    }
    System.out.println("\n--- [TEST 2] UPDATE MUESTRA FORENSE ---");
    try {
        motor.connect();
        ArrayList<Muestras_Forenses> muestras = muestraForenseDAO.findActivosConAgenciaYDetalle();
        if (muestras.isEmpty()) {
            System.out.println("[TEST 2] No hay muestras forenses para actualizar.");
        } else {
            Muestras_Forenses muestraToUpdate = muestras.get(0);
            muestraToUpdate.setEstado_Custodia("Entregada");
            if (muestraToUpdate.getDetalle() != null) {
                muestraToUpdate.getDetalle().setEstadoCustodia("Entregada");
            }
            muestraForenseDAO.update(muestraToUpdate.getId(), muestraToUpdate);
            System.out.println("[TEST 2] Muestra forense con ID " + muestraToUpdate.getId() + " actualizada a estado 'Entregada'.");
        }
    } catch (Exception e) {
        System.out.println("[ERROR TEST 2] " + e.getMessage());
    }
    System.out.println("\n--- [TEST 3] FIND MUESTRA FORENSE ---");
    try {
        motor.connect();
        ArrayList<Muestras_Forenses> muestras = muestraForenseDAO.findActivosConAgenciaYDetalle();
        if (muestras.isEmpty()) {
            System.out.println("[TEST 3] No hay muestras forenses para mostrar.");
        } else {
            System.out.println("[TEST 3] Muestras forenses encontradas:");
            for (Muestras_Forenses m : muestras) {
                System.out.println("ID: " + m.getId() + ", Nombre: " + m.getNombre() + ", Tipo: " + m.getTipo_Muestra() +
                        ", Fecha Recogida: " + m.getFecha_Recogida() + ", Estado Custodia: " + m.getEstado_Custodia());
                if (m.getDetalle() != null) {
                    System.out.println("  Detalle -> ADN Positivo: " + m.getDetalle().getAdn_positivo() +
                            ", Fecha Recogida: " + m.getDetalle().getFecha_recogida() +
                            ", Estado Custodia: " + m.getDetalle().getEstado_custodia());
                }
                if (m.getCentro() != null) {
                    System.out.println("  Centro Forense -> Nombre: " + m.getCentro().getNombre() +
                            ", Pais: " + m.getCentro().getPais() +
                            ", Fecha Fundacion: " + m.getCentro().getFecha_fundacion());
                }
            }
        }
    } catch (Exception e) {
        System.out.println("[ERROR TEST 3] " + e.getMessage());
    }
    System.out.println("\n--- [TEST 4] FIND ALL MUESTRA FORENSE ---");
    try {
        motor.connect();
        ArrayList<Muestras_Forenses> muestras = muestraForenseDAO.findAll();
        if (muestras.isEmpty()) {
            System.out.println("[TEST 4] No hay muestras forenses para mostrar.");
        } else {
            System.out.println("[TEST 4] Todas las muestras forenses:");
            for (Muestras_Forenses m : muestras) {
                System.out.println("ID: " + m.getId() + ", Nombre: " + m.getNombre() + ", Tipo: " + m.getTipo_Muestra() +
                        ", Fecha Recogida: " + m.getFecha_Recogida() + ", Estado Custodia: " + m.getEstado_Custodia());
            }
        }
    } catch (Exception e) {
        System.out.println("[ERROR TEST 4] " + e.getMessage());
    }
    System.out.println("\n--- [TEST 5] FIND MUESTRAS FORENSES BY CENTRO---");
    try {
        motor.connect();
        int centroId = 1; // ID del centro forense a buscar
        ArrayList<Muestras_Forenses> muestras = muestraForenseDAO.findByCentro(centroId);
        if (muestras.isEmpty()) {
            System.out.println("[TEST 5] No hay muestras forenses para el centro con ID " + centroId);
        } else {
            System.out.println("[TEST 5] Muestras forenses para el centro con ID " + centroId + ":");
            for (Muestras_Forenses m : muestras) {
                System.out.println("ID: " + m.getId() + ", Nombre: " + m.getNombre() + ", Tipo: " + m.getTipo_Muestra() +
                        ", Fecha Recogida: " + m.getFecha_Recogida() + ", Estado Custodia: " + m.getEstado_Custodia());
            }
        }
    } catch (Exception e) {
        System.out.println("[ERROR TEST 5] " + e.getMessage());
    }
    System.out.println("\n--- [TEST 6]FIND MUESTRA WITH INFORME---");
    try {
        motor.connect();
        int muestraId = 1; // ID de la muestra forense a buscar
        Muestras_Forenses muestra = muestraForenseDAO.findConDetalle(muestraId);
        if (muestra == null) {
            System.out.println("[TEST 6] No se encontró la muestra forense con ID " + muestraId);
        } else {
            System.out.println("[TEST 6] Muestra forense encontrada:");
            System.out.println("ID: " + muestra.getId() + ", Nombre: " + muestra.getNombre() + ", Tipo: " + muestra.getTipo_Muestra() +
                    ", Fecha Recogida: " + muestra.getFecha_Recogida() + ", Estado Custodia: " + muestra.getEstado_Custodia());
            if (muestra.getDetalle() != null) {
                System.out.println("  Detalle -> ADN Positivo: " + muestra.getDetalle().getAdn_positivo() +
                        ", Fecha Recogida: " + muestra.getDetalle().getFecha_recogida() +
                        ", Estado Custodia: " + muestra.getDetalle().getEstado_custodia());
            }
        }
    } catch (Exception e) {
        System.out.println("[ERROR TEST 6] " + e.getMessage());
    }
}
}
}
