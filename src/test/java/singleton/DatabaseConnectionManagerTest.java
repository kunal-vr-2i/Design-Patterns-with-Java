package singleton;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class DatabaseConnectionManagerTest {

    @Test
    void testSingletonInstance() {
        DatabaseConnectionManager instance1 = DatabaseConnectionManager.INSTANCE;
        DatabaseConnectionManager instance2 = DatabaseConnectionManager.INSTANCE;

        assertSame(instance1, instance2, "Both instances should be the same (singleton)");
    }

    @Test
    void testConnectionPooling() throws InterruptedException, SQLException {
        DatabaseConnectionManager manager = DatabaseConnectionManager.INSTANCE;

        Set<Connection> connections = new HashSet<>();
        int poolSize = 5;

        // Acquire all connections from the pool
        for (int i = 0; i < poolSize; i++) {
            Connection conn = manager.getConnection();
            assertNotNull(conn, "Connection should not be null");
            connections.add(conn);
        }

        assertEquals(poolSize, connections.size(), "Should retrieve distinct connections from pool");

        // Try to acquire one more connection (should block until one is returned)
        Thread releaseThread = new Thread(() -> {
            try {
                Thread.sleep(500); // simulate delay
                manager.releaseConnection(connections.iterator().next());
            } catch (InterruptedException e) {
                fail("Release thread interrupted");
            }
        });

        releaseThread.start();
        Connection extraConn = manager.getConnection(); // should succeed after release
        assertNotNull(extraConn, "Should get a connection after one is released");

        // Cleanup
        manager.releaseConnection(extraConn);
        for (Connection conn : connections) {
            manager.releaseConnection(conn);
        }
    }

    @AfterAll
    static void tearDown() throws SQLException {
        DatabaseConnectionManager.INSTANCE.shutdown();
    }
}