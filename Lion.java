/*
 * Class: CMSC203 
 * Instructor: Dr. Ahmed Tarek
 * Description: Bob’s Circus is a family-owned circus. The circus has three overarching characters and settings: Person, Animal, and Building. 
 * The owner of the circus likes to automate the circus, providing a variety of shows for audiences. Display the attributes of Person, Animal and Building. 
 * Complete the process of ticketing. Javadoc is provided to give detailed information about interfaces, classes and methods. 
 * In case you have any question please refer to Javadoc first. Lion is an animal that roars and prowls.
 * Due: 12/07/26
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Nebiyou Daniel
*/
public class Lion implements Animal {
	
    private String name;
    private int age;
    private String species;
    private String color;
    private String imagePath;

    public Lion(String name, int age, String species, String color, String imagePath) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
        this.imagePath = imagePath;
    }

    @Override
    public void makeSound() {
        System.out.println("Roar!");
    }

    @Override
    public void move() {
        System.out.println("Prowls.\n");
    }

    // GETTER METHODS
    
    @Override
    public String getName() { 
    	return name; 
    }

    @Override
    public int getAge() { 
    	return age; 
    }

    @Override
    public String getSpecies() { 
    	return species; 
    }

    @Override
    public String getColor() { 
    	return color; 
    }

    @Override
    public String getImagePath() { 
    	return imagePath; 
    }

    @Override
    public String toString() {
        return String.format("Lion [Name: %s, Age: %d, Species: %s, Color: %s]", name, age, species, color);
    }
    
}

