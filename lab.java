class Student {
    int id;
    String name;
    int marks;

    // i. Store student details
    void storeDetails(int i, String n, int m) {
        id = i;
        name = n;
        marks = m;
    }

    // ii. Display student details
    void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }

    // iii. Search student using ID
    boolean searchStudent(int searchId) {
        if (id == searchId) {
            return true;
        }
        return false;
    }

    // iv. Update marks
    void updateMarks(int newMarks) {
        marks = newMarks;
    }
}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();

        // Store student details
        s1.storeDetails(101, "Rahul", 85);
        s2.storeDetails(102, "Priya", 90);

        // Display details
        System.out.println("Student 1:");
        s1.displayDetails();

        System.out.println("\nStudent 2:");
        s2.displayDetails();

        // Search student
        int searchId = 102;

        if (s1.searchStudent(searchId)) {
            System.out.println("\nStudent with ID " + searchId + " found.");
        } 
        else if (s2.searchStudent(searchId)) {
            System.out.println("\nStudent with ID " + searchId + " found.");
        } 
        else {
            System.out.println("\nStudent not found.");
        }

        // Update marks
        s1.updateMarks(95);

        System.out.println("\nAfter updating marks:");
        s1.displayDetails();
    }
}

