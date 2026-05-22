import java.util.Comparator;

/**
 * RollnoComparator.java
 * Sorts Student objects in ascending order by roll number.
 */
public class RollnoComparator implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        return Integer.compare(a.getRollno(), b.getRollno());
    }
}
