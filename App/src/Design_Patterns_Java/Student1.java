package Design_Patterns_Java;

	//Singleton Class
	/*make private constructor
	 * create private static instance
	 * provide public static getIntsance() method
	 */
public class Student1 {

    // Step 2: private static instance
    private static Student1 student;

    private int id;
    private String name;

    // Step 1: private constructor
    private Student1() {
        this.id = 101;
        this.name = "Default Student";
        System.out.println("Student object created");
    }

    // Step 3: public static method
    public static Student1 getInstance() {
        if (student == null) {
            student = new Student1();
        }
        return student;
    }

    public void showStudent() {
        System.out.println(id + " - " + name);
    }

    // Test inside same class
    public static void main(String[] args) {
        Student1 s1 = Student1.getInstance();
        Student1 s2 = Student1.getInstance();

        s1.showStudent();
        s2.showStudent();

        System.out.println(s1 == s2); // true
    }
}





