package singleton.loggerExample;

import org.junit.jupiter.api.*;
import java.io.*;
import static org.junit.jupiter.api.Assertions.*;

class LoggerTest {

    private final ByteArrayOutputStream consoleContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(consoleContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }


    @Test
    void testSingletonOutputBehavior() {
        // First instance with ConsoleOutput
        Logger logger1 = Logger.getInstance(new ConsoleOutput());
        logger1.setLevel(LogLevel.INFO);
        logger1.info("Console message");
        String output1 = consoleContent.toString();
        assertTrue(output1.contains("Console message"));

        // Try to get instance with FileOutput, but should still use ConsoleOutput
        File tempFile = null;
        try {
            tempFile = File.createTempFile("loggerTest", ".log");
            tempFile.deleteOnExit();
            Logger logger2 = Logger.getInstance(new FileOutput(tempFile.getAbsolutePath()));
            logger2.info("File message");
            // Should still log to console, not file
            String output2 = consoleContent.toString();
            assertTrue(output2.contains("File message"));
            String fileContent = new String(java.nio.file.Files.readAllBytes(tempFile.toPath()));
            assertFalse(fileContent.contains("File message"));
        } catch (IOException e) {
            fail("IOException during test: " + e.getMessage());
        }
    }


}
