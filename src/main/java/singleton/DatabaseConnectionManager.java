package singleton;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public enum DatabaseConnectionManager {

    INSTANCE;  // The single, globally accessible instance

    private static final int POOL_SIZE = 5;
    private final BlockingQueue<Connection> connectionPool;

    private static final String URL = "jdbc:h2:mem:mydb";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    // Enum constructor runs once when INSTANCE is initialized
    DatabaseConnectionManager() {
        connectionPool = new LinkedBlockingQueue<>(POOL_SIZE);
        try {
            initializeConnectionPool();
        } catch (SQLException e) {
            throw new RuntimeException("Error initializing connection pool", e);
        }
    }

    private void initializeConnectionPool() throws SQLException {
        for (int i = 0; i < POOL_SIZE; i++) {
            connectionPool.offer(createNewConnection());
        }
    }

    private Connection createNewConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public Connection getConnection() throws InterruptedException {
        return connectionPool.take();
    }

    public void releaseConnection(Connection connection) {
        if (connection != null) {
            connectionPool.offer(connection);
        }
    }

    public void shutdown() throws SQLException {
        for (Connection conn : connectionPool) {
            conn.close();
        }
    }
}

