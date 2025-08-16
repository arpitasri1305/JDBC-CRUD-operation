import Dao.StudentDaoImplement;
import model.Student;

import java.util.List;
import java.util.Scanner;

public class App {

    private static final StudentDaoImplement studentDao = new StudentDaoImplement();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n;

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Create Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. View All Students");
            System.out.println("5. View Student By ID");
            System.out.println("0. Exit");
            System.out.print("Enter your option: ");
            n = sc.nextInt();

            switch (n) {
                case 1 -> createStudent(sc);
                case 2 -> updateStudent(sc);
                case 3 -> deleteStudent(sc);
                case 4 -> getAllStudent();
                case 5 -> getStudentById(sc);
                case 0 -> {
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid Option. Try again.");
            }
        }
    }

    private static void createStudent(Scanner sc) {
        sc.nextLine(); // Clear buffer
        System.out.print("Enter the Name: ");
        String name = sc.nextLine();

        System.out.print("Enter the Age: ");
        int age = sc.nextInt();

        if (studentDao.createStudent(name, age)) {
            System.out.println(" Student Created Successfully");
        } else {
            System.out.println("OOPS! SOMETHING WENT WRONG");
        }
    }

    private static void updateStudent(Scanner sc) {
        System.out.print("Enter the Id: ");
        int id = sc.nextInt();

        sc.nextLine(); // Clear buffer
        System.out.print("Enter the Name: ");
        String name = sc.nextLine();

        System.out.print("Enter the Age: ");
        int age = sc.nextInt();

        if (studentDao.updateStudent(id, name, age)) {
            System.out.println("Student Updated Successfully");
        } else {
            System.out.println("OOPS! SOMETHING WENT WRONG");
        }
    }

    private static void deleteStudent(Scanner sc) {
        System.out.print("Enter the Id: ");
        int id = sc.nextInt();

        if (studentDao.deleteStudent(id)) {
            System.out.println("Student Deleted Successfully");
        } else {
            System.out.println("OOPS! SOMETHING WENT WRONG");
        }
    }

    private static void getAllStudent() {
        List<Student> studentList = studentDao.getAllStudent();
        if (studentList.isEmpty()) {
            System.out.println("No record found");
        } else {
            System.out.println("\n===== Student Information =====");
            for (Student std : studentList) {
                System.out.println(std);
            }
        }
    }

    private static void getStudentById(Scanner sc) {
        System.out.print("Enter the Id: ");
        int id = sc.nextInt();

        Student student = studentDao.getStudentById(id);
        if (student != null) {
            System.out.println("\n===== Student Details =====");
            System.out.println(student);
        } else {
            System.out.println("Student not found");
        }
    }
}
