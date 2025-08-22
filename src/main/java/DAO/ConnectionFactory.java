package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static ConnectionFactory instance; //
    private static final String user = "postgres"; // final para não mudar
    private static final String password = "BancoIgor@24";
    private static final String url = "jdbc:postgresql://localhost:5432/gestao_imobiliaria";

    private ConnectionFactory() {} //

    public static ConnectionFactory getInstance() {
        if (instance == null) {
            instance = new ConnectionFactory();
        }
        return instance;
    }

    public Connection get() {
        try {
            System.out.println("Conectou");
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar ao banco", e);
        }
    }
}
