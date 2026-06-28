import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student Added Successfully!");
    }

    
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    
    public void searchStudent(int id) {

        for (Student s : students) {

            if (s.id == id) {
                System.out.println("Student Found!");
                s.display();
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    
    public void updateStudent(int id, String name, int age, String course) {

        for (Student s : students) {

            if (s.id == id) {

                s.name = name;
                s.age = age;
                s.course = course;

                System.out.println("Student Updated Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    
    public void deleteStudent(int id) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).id == id) {
                students.remove(i);
                System.out.println("Student Deleted Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

}