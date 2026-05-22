/**
 * Student.java
 * Represents a student with roll number, name, and address.
 */
public class Student {
    private int rollno;
    private String name;
    private String address;

    // Constructor
    public Student(int rollno, String name, String address) {
        this.rollno = rollno;
        this.name   = name;
        this.address = address;
    }

    // Getters
    public int    getRollno()  { return rollno;  }
    public String getName()    { return name;    }
    public String getAddress() { return address; }

    @Override
    public String toString() {
        return String.format("Student{rollno=%-3d  name=%-20s  address=%s}",
                rollno, name, address);
    }
}
