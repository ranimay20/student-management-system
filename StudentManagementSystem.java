import java.util.Scanner;

import org.omg.CORBA.DynAnyPackage.Invalid;

import java.util.ArrayList;
public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> students = new ArrayList<>();
        while (true){
        System.out.println("===== Student Management System =====");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
       int choice = scanner.nextInt();
        scanner.nextLine();
        String name = "";
        int age = 0;
        String major = "";
             if (choice == 1) {
            System.out.print("Enter student name: ");
            name = scanner.nextLine();
            System.out.print("Enter student age: ");
            age = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter student major: ");
            major = scanner.nextLine();
            students.add(name + " | " + age + " |" + major);
            System.out.println("\nStudent added successfully!");
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Major: " + major);
        } else if (choice == 2) {
            System.out.println("\n===== student Information =====");
            if (students.isEmpty()){
                System.out.println("No students available.");
            } else { 
            for (String student : students){ 
                System.out.println(student);
            }
        }
        } else if (choice == 3) {
            System.out.print("Enter new student name: ");
            name = scanner.nextLine();
            System.out.print("Enter new student age: ");
            age = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter new student major: ");
            major = scanner.nextLine();
            students.set(0, name + " | " + age + " | " + major);
            System.out.print("student updated successfully!");
        } else if (choice == 4) {
            if (students.isEmpty()){
                System.out.println("No students available.");
            } else {
                students.remove(0);
                System.out.println("Student deleted successfully!");
            }
        } else if (choice == 5) {
            System.out.println("Goodbye!");
            break;
        } else {
         System.out.println("nvalid option!");
        }
        } 
        scanner.close();
    } 
} 