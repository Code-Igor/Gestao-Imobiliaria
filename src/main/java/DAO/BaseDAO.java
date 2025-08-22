package DAO;

import java.sql.Connection;

public abstract class BaseDAO {
    protected Connection con() {
        return ConnectionFactory.getInstance().get();
    }
}