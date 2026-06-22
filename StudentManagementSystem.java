import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = FileHandler.loadStudents();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n\t\t Student Management System \n");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
        
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    FileHandler.saveStudents(students);
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // Add Student
    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("Student ID already exists.");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Course: ");
        String course = sc.nextLine();
        students.add(new Student(id, name, age, course));
        FileHandler.saveStudents(students);
        System.out.println("Student Added Successfully.");
    }

    // View Students
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No Student Records Found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    // Search Student
    static void searchStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for (Student s : students) {

            if (s.getId() == id) {
                s.display();
                return;
            }
        }
        System.out.println("Student Not Found.");
    }

    // Update Student
    static void updateStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {

            if (s.getId() == id) {
                System.out.print("Enter New Name: ");
                s.setName(sc.nextLine());
                System.out.print("Enter New Age: ");
                s.setAge(sc.nextInt());
                sc.nextLine();
                System.out.print("Enter New Course: ");
                s.setCourse(sc.nextLine());
                FileHandler.saveStudents(students);
                System.out.println("Student Updated Successfully.");
                return;
            }
        }
        System.out.println("Student Not Found.");
    }

    // Delete Student
    static void deleteStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student removeStudent = null;

        for (Student s : students) {
            if (s.getId() == id) {
                removeStudent = s;
                break;
            }
        }

        if (removeStudent != null) {
            students.remove(removeStudent);
            FileHandler.saveStudents(students);
            System.out.println("Student Deleted Successfully.");

        } else {
            System.out.println("Student Not Found.");
        }
    }
}