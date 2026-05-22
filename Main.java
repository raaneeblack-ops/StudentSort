import java.util.ArrayList;

/**
 * Main.java
 * Driver class: populates an ArrayList<Student> with 10 students,
 * then demonstrates selection sort by name and by roll number.
 */
public class Main {

    // ------------------------------------------------------------------ //
    //  Helper: print the list with a heading                              //
    // ------------------------------------------------------------------ //
    private static void printList(String heading, ArrayList<Student> students) {
        System.out.println("\n" + "=".repeat(65));
        System.out.println("  " + heading);
        System.out.println("=".repeat(65));
        for (Student s : students) {
            System.out.println("  " + s);
        }
    }

    // ------------------------------------------------------------------ //
    //  main                                                                //
    // ------------------------------------------------------------------ //
    public static void main(String[] args) {

        // ----Test Case 2 (reversed roll numbers)----------- //
        ArrayList<Student> students = new ArrayList<>();

students.add(new Student(10, "Priya Sharma",   "Mumbai, MH"));
students.add(new Student(9,  "Carlos Reyes",   "Austin, TX"));
students.add(new Student(8,  "Aisha Johnson",  "Atlanta, GA"));
students.add(new Student(7,  "Wei Zhang",      "Seattle, WA"));
students.add(new Student(6,  "Maria Gonzalez", "Miami, FL"));
students.add(new Student(5,  "James Okafor",   "Houston, TX"));
students.add(new Student(4,  "Leila Ahmadi",   "Chicago, IL"));
students.add(new Student(3,  "Tomas Novak",    "Denver, CO"));
students.add(new Student(2,  "Fatima Al-Sayed","New York, NY"));
students.add(new Student(1,  "Ryan Patel",     "Phoenix, AZ"));

        // ---- 2. Show the original (unsorted) list --------------------- //
        printList("ORIGINAL (unsorted) list", students);

        // ---- 3. Sort by NAME using NameComparator --------------------- //
        SelectionSorter.sort(students, new NameComparator());
        printList("Sorted by NAME (ascending, case-insensitive)", students);

        // ---- 4. Sort by ROLL NUMBER using RollnoComparator ------------ //
        SelectionSorter.sort(students, new RollnoComparator());
        printList("Sorted by ROLL NUMBER (ascending)", students);

        System.out.println();
    }
}
