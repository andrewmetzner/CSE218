package rbt1;

import java.util.TreeSet;
import java.util.TreeMap;
import java.util.Map;

public class Demo {
	
    public static void main(String[] args) {
        Student s1 = new Student("Alice", "Smith", 3.8);
        Student s2 = new Student("Bob", "Jones", 3.5);
        Student s3 = new Student("Charlie", "Brown", 4.0);

        TreeSet<Student> studentSet = new TreeSet<>();
        studentSet.add(s1);
        studentSet.add(s2);
        studentSet.add(s3);

        System.out.println("--- Students in TreeSet ---");
        for (Student s : studentSet) {
            System.out.println(s);
        }

        TreeMap<Student, String> studentMap = new TreeMap<>();
        studentMap.put(s1, "Computer Science");
        studentMap.put(s2, "Mathematics");
        studentMap.put(s3, "Physics");

        System.out.println("\n--- Students in TreeMap ---");
        for (Map.Entry<Student, String> entry : studentMap.entrySet()) {
            System.out.println(entry.getKey() + " | Major: " + entry.getValue());
        }
    }
}