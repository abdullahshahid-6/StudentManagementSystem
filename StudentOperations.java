import java.util.ArrayList;

public class StudentOperations {

    ArrayList<Student> list = new ArrayList<>();

    public void addStudent(Student s) {
        list.add(s);
        System.out.println("Student added successfully!");
    }

    public void viewStudents() {
        if (list.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }

        for (Student s : list) {
            System.out.println(s);
        }
    }

    public Student searchStudent(int id) {
        for (Student s : list) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public void deleteStudent(int id) {
        Student s = searchStudent(id);

        if (s != null) {
            list.remove(s);
            System.out.println("Student removed successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }
}
