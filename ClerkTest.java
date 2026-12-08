import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ClerkTest {

	private Clerk clerk;

    @BeforeEach
    public void setUp() {
        clerk = new Clerk("Sam", 30, 5, "images/sam.png");
    }

    // ===== CONSTRUCTOR TESTS =====
    @Test
    public void testConstructorCreatesPerson() {
        assertNotNull(clerk);
        assertTrue(clerk instanceof Person);
    }

    @Test
    public void testConstructorWithDifferentValues() {
        Clerk other = new Clerk("Alex", 45, 20, "images/alex.png");
        assertEquals("Alex", other.getName());
        assertEquals(45, other.getAge());
        assertEquals(20, other.getYearsWorked());
        assertEquals("Clerk", other.getJob());
        assertEquals("images/alex.png", other.getImagePath());
    }

    // ===== GETTER TESTS =====
    @Test
    public void testGetName() {
        assertEquals("Sam", clerk.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(30, clerk.getAge());
    }

    @Test
    public void testGetYearsWorked() {
        assertEquals(5, clerk.getYearsWorked());
    }

    @Test
    public void testGetJobIsAlwaysClerk() {
        assertEquals("Clerk", clerk.getJob());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/sam.png", clerk.getImagePath());
    }

    // ===== toString TEST =====
    @Test
    public void testToString() {
        String expected = "Name: Sam, Age: 30, Job: Clerk, Years Worked: 5";
        assertEquals(expected, clerk.toString());
    }

    // ===== POLYMORPHISM TEST =====
    @Test
    public void testPolymorphicToString() {
        Person person = new Clerk("Sam", 30, 5, "images/sam.png");
        assertEquals("Name: Sam, Age: 30, Job: Clerk, Years Worked: 5", person.toString());
    }
}
