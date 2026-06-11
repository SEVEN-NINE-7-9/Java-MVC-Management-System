/**
 * Controller - Connects Model and View, handles logic
 */
class StudentController {
    Student model;
    StudentView view;

    StudentController(Student model, StudentView view) {
        this.model = model;
        this.view = view;
    }

    // Getters and Setters
    void setStudentName(String name) {
        model.name = name;
    }

    String getStudentName() {
        return model.name;
    }

    void setStudentId(int id) {
        model.id = id;
    }

    int getStudentId() {
        return model.id;
    }

    void updateView() {
        view.displayStudent(model.id, model.name);
    }
}
