/*
 * Class: CMSC203
 * Instructor: Dr. Ahmed Tarek
 * Description: TicketingOffice is a Building where tickets are sold. 
 * It stores the building's color, dimensions, type and image.
 * Due: 12/07/26
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
   Print your Name here: Nebiyou Daniel
*/

public class TicketingOffice implements Building {
	
    // instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;
    private String imagePath;

    /**
     * Creates a ticketing office.
     * @param color     the color of the building
     * @param length    the length of the building
     * @param width     the width of the building
     * @param imagePath the path to the building's image
     */
    public TicketingOffice(String color, double length, double width, String imagePath) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Ticketing Office";
        this.imagePath = imagePath;
    }

    @Override
    public void setSize(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double getLength() {
        return length;
    }

    @Override
    public double getWidth() {
        return width;
    }

    @Override
    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String getColor() {
        return color;
    }

    @Override
    public void setBuildingType(String type) {
        this.buildingType = type;
    }

    @Override
    public String getBuildingType() {
        return buildingType;
    }

    @Override
    public String getImagePath() {
        return imagePath;
    }

    @Override
    public String toString() {
        return String.format("\nBuilding Type: %s \nColor: %s \nSize: %.1f x %.1f\n", buildingType, color, length, width);
    }
}
