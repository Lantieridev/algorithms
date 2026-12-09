package ar.edu.utn.frc.tup.algorithms.queens;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConsoleHelperTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setup() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    public void testPrintBanner_PrintsEngineName() {
        ConsoleHelper.printBanner();
        assertTrue(outContent.toString().contains("Professional Logical Engine"));
    }

    @Test
    public void testPrintStep_UppercasesTheMessage() {
        ConsoleHelper.printStep("board configuration");
        assertTrue(outContent.toString().contains("BOARD CONFIGURATION"));
    }

    @Test
    public void testPrintInput_PrintsTheLabel() {
        ConsoleHelper.printInput("Row (r_q):");
        assertTrue(outContent.toString().contains("Row (r_q):"));
    }

    @Test
    public void testPrintResult_PrintsTheTotal() {
        ConsoleHelper.printResult(24);
        assertTrue(outContent.toString().contains("24"));
        assertTrue(outContent.toString().contains("CALCULATION COMPLETE"));
    }

    @Test
    public void testConstructor_IsPrivate_ThisIsAUtilityClass() throws Exception {
        Constructor<ConsoleHelper> constructor = ConsoleHelper.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()));
        constructor.setAccessible(true);
        constructor.newInstance();
    }
}
