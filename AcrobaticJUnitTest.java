import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AcrobaticJUnitTest {

    private Acrobatic acrobatic;

    @BeforeEach
    public void setUp() {
        acrobatic = new Acrobatic("Mia", 25, 3, "images/mia.png");
    }

    // ===== CONSTRUCTOR TESTS =====
    @Test
    public void testConstructorCreatesPerson() {
        assertNotNull(acrobatic);
        assertTrue(acrobatic instanceof Person);
    }

    @Test
    public void testConstructorWithDifferentValues() {
        Acrobatic other = new Acrobatic("Leo", 38, 12, "images/leo.png");
        assertEquals("Leo", other.getName());
        assertEquals(38, other.getAge());
        assertEquals(12, other.getYearsWorked());
        assertEquals("Acrobatic", other.getJob());
        assertEquals("images/leo.png", other.getImagePath());
    }

    // ===== GETTER TESTS =====
    @Test
    public void testGetName() {
        assertEquals("Mia", acrobatic.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(25, acrobatic.getAge());
    }

    @Test
    public void testGetYearsWorked() {
        assertEquals(3, acrobatic.getYearsWorked());
    }

    @Test
    public void testGetJobIsAlwaysAcrobatic() {
        assertEquals("Acrobatic", acrobatic.getJob());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/mia.png", acrobatic.getImagePath());
    }

    // ===== toString TEST =====
    @Test
    public void testToString() {
        String expected = "Name: Mia, Age: 25, Job: Acrobatic, Years Worked: 3";
        assertEquals(expected, acrobatic.toString());
    }

    // ===== POLYMORPHISM TEST =====
    @Test
    public void testPolymorphicToString() {
        Person person = new Acrobatic("Mia", 25, 3, "images/mia.png");
        assertEquals("Name: Mia, Age: 25, Job: Acrobatic, Years Worked: 3", person.toString());
    }
}