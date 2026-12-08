/*
 * Class: CMSC203 
 * Instructor: Dr. Ahmed Tarek
 * Description: Bob’s Circus is a family-owned circus. The circus has three overarching characters and settings: Person, Animal, and Building. 
 * The owner of the circus likes to automate the circus, providing a variety of shows for audiences. Display the attributes of Person, Animal and Building. 
 * Complete the process of ticketing. Javadoc is provided to give detailed information about interfaces, classes and methods. 
 * In case you have any question please refer to Javadoc first. Arena is a Building where the circus shows are performed.
 * It stores the building's color, dimensions, type and image.
 * Due: 12/07/26
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Nebiyou Daniel
*/
public class Arena implements Building {
	
	//instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;
    private String imagePath;

    //constructor
    public Arena(String color, double length, double width, String imagePath) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Arena";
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
