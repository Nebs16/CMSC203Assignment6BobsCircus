import static org.junit.jupiter.api.Assertions.*;

import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.InputMismatchException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests the non-GUI logic of CircusDriverApp_GUI. The ticket methods are
 * private, so they are reached through reflection. Creating the object does
 * not start JavaFX, so no window opens.
 */
public class CircusDriverAppJUnitTest {

    private static final String LOWER = "Lower Level (No extra charge)";
    private static final String T_LEVEL = "T-Level (x2 ticket price)";
    private static final String UPPER = "Upper Level (5% discount)";

    private CircusDriverApp_GUI app;

    @BeforeEach
    public void setUp() {
        app = new CircusDriverApp_GUI();
    }

    // ===== reflection helpers =====
    private double price(String day, double base, String seat, double discount) throws Exception {
        Method m = CircusDriverApp_GUI.class.getDeclaredMethod(
                "calculateTicketPrice", String.class, double.class, String.class, double.class);
        m.setAccessible(true);
        return (Double) m.invoke(app, day, base, seat, discount);
    }

    private String details(String day, double base, String seat, double discount) throws Exception {
        Method m = CircusDriverApp_GUI.class.getDeclaredMethod(
                "getSingleTicketDetails", String.class, double.class, String.class, double.class);
        m.setAccessible(true);
        return (String) m.invoke(app, day, base, seat, discount);
    }

    // ===== calculateTicketPrice =====
    @Test
    public void testStudentTuesdayUpperLevel() throws Exception {
        // 30 * 0.95 * (1 - (0.10 + 0.10)) = 22.80 per ticket, 45.60 for 2
        assertEquals(22.80, price("Tuesday", 30, UPPER, 0.10), 0.001);
        assertEquals(45.60, 2 * price("Tuesday", 30, UPPER, 0.10), 0.001);
    }

    @Test
    public void testAdultMondayTLevel() throws Exception {
        // 30 * 2 * (1 - 0.10) = 54.00 per ticket, 108.00 for 2
        assertEquals(54.00, price("Monday", 30, T_LEVEL, 0.0), 0.001);
        assertEquals(108.00, 2 * price("Monday", 30, T_LEVEL, 0.0), 0.001);
    }

    @Test
    public void testWeekendHasNoDayDiscount() throws Exception {
        assertEquals(30.00, price("Saturday", 30, LOWER, 0.0), 0.001);
        assertEquals(30.00, price("Sunday", 30, LOWER, 0.0), 0.001);
    }

    @Test
    public void testSeniorDiscountOnWeekend() throws Exception {
        assertEquals(28.50, price("Sunday", 30, LOWER, 0.05), 0.001);
    }

    @Test
    public void testLowerLevelWeekdayNoCustomerDiscount() throws Exception {
        assertEquals(27.00, price("Wednesday", 30, LOWER, 0.0), 0.001);
    }

    @Test
    public void testUpperLevelWeekendSenior() throws Exception {
        assertEquals(27.075, price("Saturday", 30, UPPER, 0.05), 0.001);
    }

    @Test
    public void testDayNameIsCaseInsensitive() throws Exception {
        assertEquals(price("Monday", 30, LOWER, 0.0), price("MONDAY", 30, LOWER, 0.0), 0.001);
        assertEquals(price("Monday", 30, LOWER, 0.0), price("monday", 30, LOWER, 0.0), 0.001);
    }

    @Test
    public void testZeroBasePrice() throws Exception {
        assertEquals(0.0, price("Friday", 0, T_LEVEL, 0.10), 0.001);
    }

    @Test
    public void testInvalidDayThrows() throws Exception {
        Method m = CircusDriverApp_GUI.class.getDeclaredMethod(
                "calculateTicketPrice", String.class, double.class, String.class, double.class);
        m.setAccessible(true);
        InvocationTargetException ex = assertThrows(InvocationTargetException.class,
                () -> m.invoke(app, "Funday", 30.0, LOWER, 0.0));
        assertTrue(ex.getCause() instanceof IllegalArgumentException);
    }

    // ===== getSingleTicketDetails =====
    @Test
    public void testDetailsStudentTuesdayUpper() throws Exception {
        String expected = "(Day: TUESDAY, Day Discount: 10%, Customer Type Discount: 10%, "
                + "Seat: Upper Level (5% discount))";
        assertEquals(expected, details("Tuesday", 30, UPPER, 0.10));
    }

    @Test
    public void testDetailsAdultMondayTLevel() throws Exception {
        String expected = "(Day: MONDAY, Day Discount: 10%, Customer Type Discount: 0%, "
                + "Seat: T-Level (x2 ticket price))";
        assertEquals(expected, details("Monday", 30, T_LEVEL, 0.0));
    }

    @Test
    public void testDetailsWeekend() throws Exception {
        String expected = "(Day: SATURDAY, Day Discount: 0%, Customer Type Discount: 5%, "
                + "Seat: Lower Level (No extra charge))";
        assertEquals(expected, details("Saturday", 30, LOWER, 0.05));
    }

    // ===== captureConsole =====
    @Test
    public void testCaptureConsole() throws Exception {
        Method m = CircusDriverApp_GUI.class.getDeclaredMethod("captureConsole", Runnable.class);
        m.setAccessible(true);
        Runnable action = () -> System.out.print("Hello Circus");

        PrintStream before = System.out;
        String captured = (String) m.invoke(app, action);

        assertEquals("Hello Circus", captured);
        assertSame(before, System.out);
    }

    // ===== DayOfWeek enum =====
    @Test
    public void testWeekdayDiscounts() {
        assertEquals(0.10, DayOfWeek.MONDAY.getDiscount(), 0.001);
        assertEquals(0.10, DayOfWeek.TUESDAY.getDiscount(), 0.001);
        assertEquals(0.10, DayOfWeek.WEDNESDAY.getDiscount(), 0.001);
        assertEquals(0.10, DayOfWeek.THURSDAY.getDiscount(), 0.001);
        assertEquals(0.10, DayOfWeek.FRIDAY.getDiscount(), 0.001);
    }

    @Test
    public void testWeekendDiscounts() {
        assertEquals(0.0, DayOfWeek.SATURDAY.getDiscount(), 0.001);
        assertEquals(0.0, DayOfWeek.SUNDAY.getDiscount(), 0.001);
    }

    @Test
    public void testDayOfWeekHasSevenDays() {
        assertEquals(7, DayOfWeek.values().length);
    }

    // ===== CustomInputMismatchException =====
    @Test
    public void testCustomExceptionMessage() {
        CustomInputMismatchException ex = new CustomInputMismatchException("Please enter a whole number.");
        assertEquals("Please enter a whole number.", ex.getMessage());
    }

    @Test
    public void testCustomExceptionIsInputMismatchException() {
        assertThrows(InputMismatchException.class, () -> {
            throw new CustomInputMismatchException("bad input");
        });
    }
}