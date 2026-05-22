import java.util.Comparator;

/**
 * NameComparator.java
 * Sorts Student objects alphabetically by name (case-insensitive).
 */
public class NameComparator implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        return a.getName().compareToIgnoreCase(b.getName());
    }
}
