import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students;

    public StudentManager() {
        students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void modifyMarks(String kkuId, int[] newMarks) {
        for (Student student : students) {
            if (student.getKkuId().equals(kkuId)) {
                student.setMarks(newMarks);
                System.out.println("Marks updated for student: " + student.getName());
                break;
            }
        }
    }

    public void displayStudentStatus() {
        for (Student student : students) {
            System.out.println("Student: " + student.getName() + " - Status: " + (student.checkPassStatus() ? "Pass" : "Fail"));
        }
    }

    public void displayStudentDetails(String kkuId) {
        for (Student student : students) {
            if (student.getKkuId().equals(kkuId)) {
                System.out.println("Name: " + student.getName());
                System.out.println("KKU ID: " + student.getKkuId());
                System.out.println("Courses: " + student.getNumCourses());
                System.out.println("Marks: " + java.util.Arrays.toString(student.getMarks()));
            }
        }
    }
}
