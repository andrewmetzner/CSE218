package model;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.function.Predicate;

public class CourseBag implements Serializable {
	private Course[] arr;
	private int nElems;
	
//	private static CourseBag theBag;
	
	public CourseBag(int maxSize) {
		arr = new Course [maxSize];
		nElems = 0;
	}
	
	public void insert(Course course) {
		arr[nElems++] = course;
//		save();
	}
	
//	public static CourseBag getCourseBag() {
//		if (theBag == null) {
//			return new CourseBag(Settings.MAX_COURSE_BAG_SIZE.getSize());
//		} else {
//			return theBag;
//		}
//	}
	
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < nElems; i++) {
            sb.append(arr[i].toString()).append("\n");
        }
        return sb.toString();
    }
    // old
//	public String toString() {
//		System.out.println();
//		String str = "";
//		for(int i = 0; i < nElems; i++) {
//			str += arr[i].toString() + "\n";
//		}
//		return str;
//	}
	
	
	
	public Course searchByCourseName(String courseName) {
		for (int i = 0; i < nElems; i++) {
			if (arr[i].getCourseName().equalsIgnoreCase(courseName)) {
				return arr[i];
			}
		}
		return null;
	}
	
	public Course[] remove(Predicate<Course> p) {
		Course[] tempArr = new Course[nElems];
		int matchCount = 0;
		for (int i = 0; i < nElems; i++) {
			if(p.test(arr[i])) {
				tempArr[matchCount++] = arr[i];
				arr[i] = arr[nElems-1];
				i--;
				nElems--;
			}
		}
//		save();
		return Arrays.copyOf(tempArr, matchCount);
	}
	
	public Course[] search(Predicate<Course> p) {
		Course[] temp = new Course[nElems];
		int matchCount = 0;
		for(int i = 0; i < nElems; i++) {
			if(p.test(arr[i])) {
				temp[matchCount++] = arr[i];
			}
		}
		return Arrays.copyOf(temp, matchCount);
	}
	
	public void display() {
		System.out.println("Course bag:"); 
		for(int i = 0; i < nElems; i++) {
			System.out.println(arr[i]);
		}
		System.out.println();
	}
	
	
	// no longer need save() and load() here because the bags are saved for each Person/Student
//	public void save() {
//		try {
//			FileOutputStream fos = new FileOutputStream("data/CourseBagArr.dat");
//			ObjectOutputStream oos = new ObjectOutputStream(fos);
//			oos.writeObject(arr);
//			oos.write(nElems);
//			oos.close();
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
//	}
	
//	public void load() {
//		try {
//			FileInputStream fis = new FileInputStream("data/CourseBagArr.dat");
//			ObjectInputStream ois = new ObjectInputStream(fis);
//			arr = ((CourseBag) (ois.readObject())).arr;
//			nElems = ((CourseBag) (ois.readObject())).nElems;
//			ois.close();
//		} catch (IOException | ClassNotFoundException e) {
//			e.printStackTrace();
//		}
//	}
	
}
