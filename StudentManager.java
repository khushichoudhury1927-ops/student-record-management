import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> studentList = new ArrayList<>();

    public void addStudent(int id, String name, double marks) {
        if (findById(id) != null) {
            System.out.println("  A student with ID " + id + " already exists.");
            return;
        }
        if (marks < 0 || marks > 100) {
            System.out.println("  Marks must be between 0 and 100.");
            return;
        }
        studentList.add(new Student(id, name, marks));
        System.out.println("  Student added successfully.");
    }

    public void viewAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("  No student records found.");
            return;
        }
        System.out.println();
        System.out.println("  +--------+----------------------+----------+");
        System.out.println("  | ID     | Name                 | Marks    |");
        System.out.println("  +--------+----------------------+----------+");
        for (Student s : studentList) {
            System.out.println("  " + s);
        }
        System.out.println("  +--------+----------------------+----------+");
        System.out.println("  Total: " + studentList.size() + " student(s)");
    }

    public void updateStudent(int id, String newName, double newMarks) {
        Student student = findById(id);
        if (student == null) {
            System.out.println("  No student found with ID " + id + ".");
            return;
        }
        if (newMarks < 0 || newMarks > 100) {
            System.out.println("  Marks must be between 0 and 100.");
            return;
        }
        student.setName(newName);
        student.setMarks(newMarks);
        System.out.println("  Student record updated successfully.");
    }

    public void deleteStudent(int id) {
        Student student = findById(id);
        if (student == null) {
            System.out.println("  No student found with ID " + id + ".");
            return;
        }
        studentList.remove(student);
        System.out.println("  Student with ID " + id + " deleted successfully.");
    }

    private Student findById(int id) {
        for (Student s : studentList) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }
}
