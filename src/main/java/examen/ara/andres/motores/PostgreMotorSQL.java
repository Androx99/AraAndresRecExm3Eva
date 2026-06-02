package examen.ara.andres.motores;

import java.sql.DriverManager;

public class PostgreMotorSQL extends MotorSQL {
    private static final String URL =
            "jdbc:postgresql://database-2.cxhptkfuwfna.us-east-1.rds.amazonaws.com:5432/postgres";
    private static final String USER =
            "postgres";
    private static final String PASSWORD =
            "12345678";
    private static final String DRIVER =
            "org.postgresql.Driver";

    public PostgreMotorSQL() {
        super(
                URL,
                USER,
                PASSWORD,
                DRIVER
        );
    }

    @Override
    public void connect() {
        try {
            Class.forName(driver);
            conn = DriverManager.getConnection(
                    url,
                    user,
                    password
            );
            // System.out.println("CONEXIÓN POSTGRESQL AWS RDS OK");
        } catch (Exception e) {
            System.out.println("[ERROR CONEXIÓN POSTGRESQL]: " + e.getMessage());
        }
    }
}
