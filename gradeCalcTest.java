import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class gradeCalcTest {

    gradeCalc grCalculation;

    // 🔹 BEFORE EACH TEST
    @BeforeEach
    void setUp() {
        System.out.println("🔧 Setup running...");
        grCalculation = new gradeCalc();
    }

    // 🔹 AFTER EACH TEST
    @AfterEach
    void tearDown() {
        System.out.println("🧹 Cleanup done...");
    }

    // ✅ SUCCESS TEST
    @Test
    void testPass_A() {
        assertEquals("A", grCalculation.grade(75));
    }

    // ❌ FAILED TEST
    @Test
    void testFail_A() {
        assertEquals("A", grCalculation.grade(10)); // wrong → should fail
    }

    // 🔁 REPEATED TEST (SUCCESS)
    @RepeatedTest(3)
    void repeatSuccessTest() {
        assertEquals("O", grCalculation.grade(95));
    }

    // 🔁 REPEATED TEST (FAIL)
    @RepeatedTest(2)
    void repeatFailTest() {
        assertEquals("A", grCalculation.grade(30)); // wrong → fail
    }

    // ⚠️ EXCEPTION TEST (SUCCESS)
    @Test
    void testExceptionPass() {
        assertThrows(IllegalArgumentException.class, () -> {
            grCalculation.grade(-5);
        });
    }

    // ❌ EXCEPTION TEST (FAIL)
    @Test
    void testExceptionFail() {
        assertThrows(IllegalArgumentException.class, () -> {
            grCalculation.grade(50); // no exception → fail
        });
    }
}