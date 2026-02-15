import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();

        int choice;

        do {
            System.out.println("\n===============================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM   ");
            System.out.println("===============================");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Edit Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("❌ Invalid input! Enter a number: ");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Roll Number: ");
                    int roll = getValidInt(sc);

                    System.out.print("Enter Grade (A/B/C/D): ");
                    String grade = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = getValidInt(sc);

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    if (name.isEmpty() || grade.isEmpty() || dept.isEmpty()) {
                        System.out.println("⚠ Fields cannot be empty!");
                        break;
                    }

                    Student student = new Student(name, roll, grade, age, dept);

                    if (sms.addStudent(student)) {
                        System.out.println("✅ Student added successfully!");
                    } else {
                        System.out.println("❌ Roll number already exists!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Roll Number to Remove: ");
                    int removeRoll = getValidInt(sc);

                    if (sms.removeStudent(removeRoll)) {
                        System.out.println("✅ Student removed successfully!");
                    } else {
                        System.out.println("❌ Student not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll Number to Search: ");
                    int searchRoll = getValidInt(sc);

                    Student found = sms.searchStudent(searchRoll);
                    if (found != null) {
                        System.out.println("✅ Student Found:");
                        System.out.println(found);
                    } else {
                        System.out.println("❌ Student not found!");
                    }
                    break;

                case 4:
                    sms.displayAllStudents();
                    break;

                case 5:
                    System.out.print("Enter Roll Number to Edit: ");
                    int editRoll = getValidInt(sc);

                    Student existing = sms.searchStudent(editRoll);
                    if (existing == null) {
                        System.out.println("❌ Student not found!");
                        break;
                    }

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Grade: ");
                    String newGrade = sc.nextLine();

                    System.out.print("Enter New Age: ");
                    int newAge = getValidInt(sc);

                    System.out.print("Enter New Department: ");
                    String newDept = sc.nextLine();

                    if (newName.isEmpty() || newGrade.isEmpty() || newDept.isEmpty()) {
                        System.out.println("⚠ Fields cannot be empty!");
                        break;
                    }

                    if (sms.editStudent(editRoll, newName, newGrade, newAge, newDept)) {
                        System.out.println("✅ Student updated successfully!");
                    } else {
                        System.out.println("❌ Update failed!");
                    }
                    break;

                case 6:
                    System.out.println("👋 Exiting... Thank you!");
                    break;

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }

    
    public static int getValidInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("❌ Invalid input! Enter a valid number: ");
            sc.next();
        }
        int num = sc.nextInt();
        sc.nextLine();
        return num;
    }
}
