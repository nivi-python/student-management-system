import java.util.*;
import java.io.*;

public class Main {
    static ArrayList<Student> students = new ArrayList<>();
    static HashMap<Integer, Student> studentMap = new HashMap<>();
    static HashSet<Integer> usedIds = new HashSet<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadFromFile();
        while (true) {
            System.out.println("\n--- STUDENT MANAGEMENT ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Edit Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Choose: ");
            try {
                int choice = Integer.parseInt(sc.nextLine());
                if (choice == 1) addStudent();
                else if (choice == 2) viewStudents();
                else if (choice == 3) searchStudent();
                else if (choice == 4) editStudent();
                else if (choice == 5) deleteStudent();
                else if (choice == 6) { saveToFile(); break; }
                else System.out.println("Invalid choice!");
            } catch (NumberFormatException e) {
                System.out.println("Error: Number mattum podu ma!");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // Method - Parameter Passing
    static void addStudent() {
        try {
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(sc.nextLine());
            if (usedIds.contains(id)) {
                throw new Exception("Indha ID already iruku!");
            }
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Course: ");
            String course = sc.nextLine();
            Student s = new Student(id, name, course);
            students.add(s);
            studentMap.put(id, s);
            usedIds.add(id);
            saveToFile();
            System.out.println("Student Added Successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void viewStudents() {
        if (students.isEmpty()) System.out.println("No students!");
        for (Student s : students) s.display();
    }

    static void searchStudent() {
        System.out.print("Enter ID to search: ");
        try {
            int id = Integer.parseInt(sc.nextLine());
            Student s = studentMap.get(id);
            if (s != null) s.display();
            else System.out.println("Student not found!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void editStudent() {
        System.out.print("Enter ID to edit: ");
        try {
            int id = Integer.parseInt(sc.nextLine());
            Student s = studentMap.get(id);
            if (s == null) { System.out.println("Not found!"); return; }
            System.out.print("New Name: ");
            s.name = sc.nextLine();
            System.out.print("New Course: ");
            s.course = sc.nextLine();
            saveToFile();
            System.out.println("Updated!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        try {
            int id = Integer.parseInt(sc.nextLine());
            Student s = studentMap.remove(id);
            if (s != null) {
                students.remove(s);
                usedIds.remove(id);
                saveToFile();
                System.out.println("Deleted!");
            } else System.out.println("Not found!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // File Reading / Writing with throws handling
    static void saveToFile() {
        try (FileWriter fw = new FileWriter("students.txt")) {
            for (Student s : students) fw.write(s.toFile() + "\n");
        } catch (IOException e) {
            System.out.println("File Save Error: " + e.getMessage());
        }
    }

    static void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                Student s = new Student(Integer.parseInt(parts[0]), parts[1], parts[2]);
                students.add(s); studentMap.put(s.id, s); usedIds.add(s.id);
            }
        } catch (IOException e) {
            // First time file irukadhu, paravala
        }
    }
}
