/*
 * Class: CMSC203
 * Instructor: Dr. Ahmed Tarek
 * Description: Acrobatic is a Person who performs acrobatic acts in the circus.
 * Due: 12/7/26
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
   Print your Name here: Nebiyou Daniel
*/
public class Acrobatic extends Person {
	
	/**
     * Creates an acrobat. The job is always "Acrobatic".
     * name:        the acrobat's name
     * age:         the acrobat's age
     * yearsWorked: years the acrobat has worked at the circus
     * imagePath:   path to the acrobat's image
     */
    public Acrobatic(String name, int age, int yearsWorked, String imagePath) {
        super(name, age, yearsWorked, "Acrobatic", imagePath);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
