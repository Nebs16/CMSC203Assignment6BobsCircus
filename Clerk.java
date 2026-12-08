/*
 * Class: CMSC203
 * Instructor: Dr. Ahmed Tarek
 * Description: Clerk is a Person who works at the circus ticketing office.
 * Due: 12/7/26
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
   Print your Name here: Nebiyou Daniel
*/
public class Clerk extends Person {
	
	/**
     * Creates a clerk. The job is always "Clerk".
     * name        the clerk's name
     * age         the clerk's age
     * yearsWorked years the clerk has worked at the circus
     * imagePath   path to the clerk's image
     */
    public Clerk(String name, int age, int yearsWorked, String imagePath) {
        super(name, age, yearsWorked, "Clerk", imagePath);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
