import java.util.Objects;

public class MoneyTest {
    public static void main(String[] args) {
        MoneyTest tests = new MoneyTest();
        int failures = 0;
        failures += run("testMultiplication", tests::testMultiplication);
        failures += run("testEquality", tests::testEquality);
        failures += run("testFrancMultiplication", tests::testFrancMultiplication);

        if (failures > 0) {
            throw new AssertionError(failures + " test(s) failed");
        }
    }

    public void testMultiplication() {
        Dollar five = new Dollar(5);
        assertEquals(new Dollar(10), five.times(2));
        assertEquals(new Dollar(15), five.times(3));
    }

    public void testEquality() {
        assertTrue(new Dollar(5).equals(new Dollar(5)));
        assertFalse(new Dollar(5).equals(new Dollar(6)));
        assertTrue(new Franc(5).equals(new Franc(5)));
        assertFalse(new Franc(5).equals(new Franc(6)));
    }

    public void testFrancMultiplication() {
        Franc five = new Franc(5);
        assertEquals(new Franc(10), five.times(2));
        assertEquals(new Franc(15), five.times(3));
    }

    private static int run(String name, Runnable test) {
        try {
            test.run();
            System.out.println("PASS " + name);
            return 0;
        } catch (AssertionError error) {
            System.err.println("FAIL " + name + ": " + error.getMessage());
            return 1;
        }
    }

    private static void assertEquals(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError("expected " + expected + " but was " + actual);
        }
    }

    private static void assertTrue(boolean condition) {
        assertEquals(true, condition);
    }

    private static void assertFalse(boolean condition) {
        assertEquals(false, condition);
    }
}
