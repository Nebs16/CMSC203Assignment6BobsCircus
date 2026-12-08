import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

	 private TicketingOffice office;

	 @BeforeEach
	 public void setUp() {
	     office = new TicketingOffice("Green", 30.0, 15.0, "images/office.png");
	 }

	    // ===== CONSTRUCTOR TESTS =====
	    @Test
	 public void testConstructorCreatesBuilding() {
	     assertNotNull(office);
	     assertTrue(office instanceof Building);
	 }

	 @Test
	 public void testConstructorWithDifferentValues() {
	     TicketingOffice other = new TicketingOffice("Yellow", 12.5, 8.75, "images/other.png");
	     assertEquals("Yellow", other.getColor());
	     assertEquals(12.5, other.getLength(), 0.001);
	     assertEquals(8.75, other.getWidth(), 0.001);
	     assertEquals("Ticketing Office", other.getBuildingType());
	     assertEquals("images/other.png", other.getImagePath());
	 }

	 // ===== GETTER TESTS =====
	 @Test
	 public void testGetColor() {
	     assertEquals("Green", office.getColor());
	 }

	 @Test
	 public void testGetLength() {
	     assertEquals(30.0, office.getLength(), 0.001);
	 }

	 @Test
	 public void testGetWidth() {
	     assertEquals(15.0, office.getWidth(), 0.001);
	 }

	 @Test
	 public void testGetBuildingTypeDefault() {
	     assertEquals("Ticketing Office", office.getBuildingType());
	 }

	 @Test
	 public void testGetImagePath() {
	     assertEquals("images/office.png", office.getImagePath());
	 }

	 // ===== SETTER TESTS =====
	 @Test
	 public void testSetSize() {
	     office.setSize(40.0, 20.0);
	     assertEquals(40.0, office.getLength(), 0.001);
	     assertEquals(20.0, office.getWidth(), 0.001);
	 }

	 @Test
	 public void testSetColor() {
	     office.setColor("Purple");
	     assertEquals("Purple", office.getColor());
	 }

	 @Test
	 public void testSetBuildingType() {
	     office.setBuildingType("Main Office");
	     assertEquals("Main Office", office.getBuildingType());
	 }

	 // ===== toString TESTS =====
	 @Test
	 public void testToString() {
	     String expected = "\nBuilding Type: Ticketing Office \nColor: Green \nSize: 30.0 x 15.0\n";
	     assertEquals(expected, office.toString());
	 }

	 @Test
	 public void testToStringAfterChanges() {
	    office.setColor("Purple");
	    office.setSize(40.0, 20.0);
	    String expected = "\nBuilding Type: Ticketing Office \nColor: Purple \nSize: 40.0 x 20.0\n";
	    assertEquals(expected, office.toString());
	 }
}
