/**
 * Week 10 - Java MVC-Based Student Management System
 * Architecture: Model → View → Controller
 */
public class MVCMain {
    public static void main(String[] args) {

        // Step 1: Create Model (Data)
        Student model = new Student(1, "Yashaswi");

        // Step 2: Create View (Output)
        StudentView view = new StudentView();

        // Step 3: Create Controller (Logic)
        StudentController controller = new StudentController(model, view);

        // Display initial student
        System.out.println("\n--- Initial Student Data ---");
        controller.updateView();

        // Update student via controller
        controller.setStudentName("Seven");
        controller.setStudentId(2);

        // Display updated student
        System.out.println("\n--- Updated Student Data ---");
        controller.updateView();
    }
}
