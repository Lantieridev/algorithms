package ar.edu.utn.frc.tup.algorithms.queens;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AppTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final InputStream originalIn = System.in;

    @BeforeEach
    public void setup() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }

    private void provideInput(String data) {
        System.setIn(new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8)));
    }

    @Test
    public void testMain_NoObstacles_PrintsCorrectResult() {
        // n=8, k=0, r_q=4, c_q=4 -> no obstacle loop, matches Queen's own no-obstacle case
        provideInput("8\n0\n4\n4\n");

        App.main(new String[] {});

        assertTrue(outContent.toString().contains("Total Attackable Squares: " + ConsoleHelper.WHITE + ConsoleHelper.BOLD + "27"));
    }

    @Test
    public void testMain_WithObstacles_ReadsEachObstaclePair() {
        // n=8, k=1, r_q=4, c_q=4, obstacle at (6,6) -> matches QueenTest's up-right case (24)
        provideInput("8\n1\n4\n4\n6\n6\n");

        App.main(new String[] {});

        assertTrue(outContent.toString().contains("24"));
    }

    @Test
    public void testMain_InvalidInput_RetriesUntilAValidNumberIsEntered() {
        // First value for n is garbage; App must reprompt instead of crashing.
        provideInput("not-a-number\n8\n0\n4\n4\n");

        App.main(new String[] {});

        String output = outContent.toString();
        assertTrue(output.contains("Invalid input"));
        assertTrue(output.contains("27"));
    }

    @Test
    public void testConstructor_IsPrivate_ThisIsAnEntryPointClass() throws Exception {
        Constructor<App> constructor = App.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()));
        constructor.setAccessible(true);
        constructor.newInstance();
    }
}
