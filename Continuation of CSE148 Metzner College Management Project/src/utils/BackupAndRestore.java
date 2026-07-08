package utils;

//import model.CourseBag;
import model.PersonBag;

public class BackupAndRestore {
	
//	public static void restore() {
////		PersonBag personBag = PersonBag.getPersonBag();
//		restorePersonBag();
////		CourseBag courseBag = CourseBag.getCourseBag();
////		restoreCourseBag();
// 	}
	
	public static void backupPersonBag() {
		PersonBag theBag = PersonBag.getPersonBag();
		theBag.save();
	}
	
	public static void restorePersonBag() {
		PersonBag theBag = PersonBag.getPersonBag();
		theBag = PersonBag.load();
	}
	
	
}
