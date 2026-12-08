import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LionJUnitTest {

    private Lion lion;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
        lion = new Lion("Leo", 5, "African Lion", "Golden", "images/lion.png");
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
        outputStream.reset();
    }

    // ===== CONSTRUCTOR / INTERFACE TESTS =====
    @Test
    public void testConstructorCreatesAnimal() {
        assertNotNull(lion);
        assertTrue(lion instanceof Animal);
    }

    @Test
    public void testConstructorWithDifferentValues() {
        Lion other = new Lion("Nala", 8, "Barbary Lion", "Tan", "images/nala.png");
        assertEquals("Nala", other.getName());
        assertEquals(8, other.getAge());
        assertEquals("Barbary Lion", other.getSpecies());
        assertEquals("Tan", other.getColor());
        assertEquals("images/nala.png", other.getImagePath());
    }

    // ===== GETTER TESTS =====
    @Test
    public void testGetName() {
        assertEquals("Leo", lion.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(5, lion.getAge());
    }

    @Test
    public void testGetSpecies() {
        assertEquals("African Lion", lion.getSpecies());
    }

    @Test
    public void testGetColor() {
        assertEquals("Golden", lion.getColor());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/lion.png", lion.getImagePath());
    }

    // ===== toString TEST =====
    @Test
    public void testToString() {
        String expected = "Lion [Name: Leo, Age: 5, Species: African Lion, Color: Golden]";
        assertEquals(expected, lion.toString());
    }

    // ===== makeSound TEST (portable) =====
    @Test
    public void testMakeSound() {
        lion.makeSound();
        assertEquals("Roar!" + System.lineSeparator(), outputStream.toString());
    }

    // ===== move TEST (portable, matches extra newline) =====
    @Test
    public void testMove() {
        lion.move();

        String output = outputStream.toString().replace("\r\n", "\n");

        assertEquals("Prowls.\n\n", output);
    }
}
