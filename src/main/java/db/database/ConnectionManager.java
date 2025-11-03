package db.database;

import java.sql.*;
import java.util.List;

public class ConnectionManager {

    private final Connection con;

    public ConnectionManager(String url, String username, String passwd) throws SQLException {
        con = createConnection(url, username, passwd);
    }

    private Connection createConnection(String url,
                                        String username,
                                        String password) throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    public void execute(String sql, Object... params) throws SQLException {
        PreparedStatement ps = con.prepareStatement(sql);
        setParameters(ps, params);
        ps.execute();
    }

    public Connection getConnection() {
        return con;
    }

    private void setParameters(PreparedStatement statement, Object[] params) throws SQLException {
        for (int i = 0; i < params.length; i++) {
            statement.setObject(i + 1, params[i]);
        }
    }
}
