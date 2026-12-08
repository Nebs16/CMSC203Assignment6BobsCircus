import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Arena("Red", 100.0, 50.0, "images/arena.png");
    }

    // ===== CONSTRUCTOR TESTS =====
    @Test
    public void testConstructorCreatesBuilding() {
        assertNotNull(arena);
        assertTrue(arena instanceof Building);
    }

    @Test
    public void testConstructorWithDifferentValues() {
        Arena other = new Arena("Blue", 80.5, 40.25, "images/other.png");
        assertEquals("Blue", other.getColor());
        assertEquals(80.5, other.getLength(), 0.001);
        assertEquals(40.25, other.getWidth(), 0.001);
        assertEquals("Arena", other.getBuildingType());
        assertEquals("images/other.png", other.getImagePath());
    }

    // ===== GETTER TESTS =====
    @Test
    public void testGetColor() {
        assertEquals("Red", arena.getColor());
    }

    @Test
    public void testGetLength() {
        assertEquals(100.0, arena.getLength(), 0.001);
    }

    @Test
    public void testGetWidth() {
        assertEquals(50.0, arena.getWidth(), 0.001);
    }

    @Test
    public void testGetBuildingTypeDefault() {
        assertEquals("Arena", arena.getBuildingType());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/arena.png", arena.getImagePath());
    }

    // ===== SETTER TESTS =====
    @Test
    public void testSetSize() {
        arena.setSize(22.0, 11.0);
        assertEquals(22.0, arena.getLength(), 0.001);
        assertEquals(11.0, arena.getWidth(), 0.001);
    }

    @Test
    public void testSetColor() {
        arena.setColor("Brown");
        assertEquals("Brown", arena.getColor());
    }

    @Test
    public void testSetBuildingType() {
        arena.setBuildingType("Main Arena");
        assertEquals("Main Arena", arena.getBuildingType());
    }

    // ===== toString TESTS =====
    @Test
    public void testToString() {
        String expected = "\nBuilding Type: Arena \nColor: Red \nSize: 100.0 x 50.0\n";
        assertEquals(expected, arena.toString());
    }

    @Test
    public void testToStringAfterChanges() {
        arena.setColor("Brown");
        arena.setSize(22.0, 11.0);
        String expected = "\nBuilding Type: Arena \nColor: Brown \nSize: 22.0 x 11.0\n";
        assertEquals(expected, arena.toString());
    }
}