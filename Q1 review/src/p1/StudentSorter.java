package p1;

public class StudentSorter {
    private Student[] a;      // Array of Student objects
    private int nElems;       // Number of data items

    public StudentSorter(int maxSize) {
        a = new Student[maxSize];
        nElems = 0;
    }

    public void insert(String name, double gpa) {
        a[nElems] = new Student(name, gpa);
        nElems++;
    }

    public void display() {
        for(int i = 0; i < nElems; i++) {
            System.out.println(a[i]);
        }
    }

    // --- INSERTION SORT ---
    public void insertionSort() {
        int in, out;
        for(out = 1; out < nElems; out++) {
            Student temp = a[out]; // Pull out the 'marked' student
            in = out;
            
            // Shift students to the right if they have a LOWER GPA 
            // than our temp student (using compareTo)
            while(in > 0 && a[in - 1].compareTo(temp) > 0) {
                a[in] = a[in - 1];
                in--;
            }
            a[in] = temp;
        }
    }
}