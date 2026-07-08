package p1;

public class Student implements Comparable<Student> {
    private String name;
    private double gpa;

    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    // Getters for name and gpa
    public String getName() { return name; }
    public double getGpa() { return gpa; }

    @Override
    public int compareTo(Student other) {
        // For descending order: compare 'other' to 'this'
        if (other.gpa > this.gpa) return 1;
        if (other.gpa < this.gpa) return -1;
        return 0;
    }

    @Override
    public String toString() {
        return name + " (" + gpa + ")";
    }
}