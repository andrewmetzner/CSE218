package model;

import java.io.*;
import java.util.Arrays;
import java.util.function.Predicate;

/*
 * Field persistentIdCount is necessary to be loaded and saved
 * because upon closing the program or reloading the file, there is no persistence in id counts
 * thus insert() won't be able to insert new Persons into the bag properly
 * 
 * New remove(), save(), and load() methods created because of issues with persistence
 * 
 * Issue: once a Person was removed, especially at the end of the Bag array
 *  	  there was an issue when reloading the file or program,
 *        where a new student would not be inserted properly or at all.
 *        This method is consistent with data persistence.
 *        
 *        If an ID 00000002 is deleted, it is no longer usable.
 *        The load() and save() methods consistently save and load id count persistence
 *        so future additions to modified array are not improperly inserted with insert()
 *        
 */

public class PersonBag implements Serializable {
    private Person[] arr;
    private int nElems;
    private int persistentIdCount; // IdCounts need to be persistent when the program/file is reloaded

    private static PersonBag theBag;
    
    private PersonBag(int maxSize) {
        arr = new Person[maxSize];
        nElems = 0;
    }
    
    // singleton design pattern
    public static PersonBag getPersonBag() {
    	theBag = load();
    	if(theBag == null) {
    		return new PersonBag(Settings.MAX_PERSON_BAG_SIZE.getSize());
    	} else {
    		Person.setIdCount(theBag.persistentIdCount); 
    	    return theBag;
    	}
    }
    
    public static void setTheBag(PersonBag theBag) {
		PersonBag.theBag = theBag;
	}

	public Person[] getArr() {
		return arr;
	}

	public void setArr(Person[] arr) {
		this.arr = arr;
	}

	public int getnElems() {
		return nElems;
	}

	public void setnElems(int nElems) {
		this.nElems = nElems;
	}

	public void insert(Person p) {
        arr[nElems++] = p;
        save();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < nElems; i++) {
            sb.append(arr[i].toString()).append("\n");
        }
        return sb.toString();
    }

    public Person searchByLastName(String lastName) {
        for (int i = 0; i < nElems; i++) {
            if (arr[i].getName().getLastName().equalsIgnoreCase(lastName)) {
                return arr[i];
            }
        }
        return null;
    }

    public Person searchById(String id) {
        for (int i = 0; i < nElems; i++) {
            if (arr[i].getId().equalsIgnoreCase(id)) {
                return arr[i];
            }
        }
        return null;
    }

    public Person[] search(Predicate<Person> p) {
        Person[] tempArr = new Person[nElems];
        int matchCount = 0;
        for (int i = 0; i < nElems; i++) {
            if (p.test(arr[i])) {
                tempArr[matchCount++] = arr[i];
            }
        }
        return Arrays.copyOf(tempArr, matchCount);
    }
    
    
    public Person[] remove(Predicate<Person> p) {
        Person[] removedArr = new Person[nElems];
        int removedCount = 0;
        
        int writeIndex = 0; 
        
        for (int i = 0; i < nElems; i++) {
            Person currentPerson = arr[i];

            if (p.test(currentPerson)) {
                removedArr[removedCount++] = currentPerson;
            } else {
                arr[writeIndex] = currentPerson;
                writeIndex++;
            }
        }
        
        nElems = writeIndex;
        
        save();
        return Arrays.copyOf(removedArr, removedCount);
    }
    
	public void save() {
        this.persistentIdCount = Person.getIdCount(); 
        
		try {
			FileOutputStream fos = new FileOutputStream("data/PersonBagArr.dat");
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(this);
			oos.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static PersonBag load() {
		try {
			File file = new File("data/PersonBagArr.dat");
			if (file.exists()) {
				FileInputStream fis = new FileInputStream("data/PersonBagArr.dat");
				ObjectInputStream ois = new ObjectInputStream(fis);
				PersonBag bag = ((PersonBag) (ois.readObject()));
				ois.close();
                
                Person.setIdCount(bag.persistentIdCount); 
                
				return bag;
			}
		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		return new PersonBag(Settings.MAX_PERSON_BAG_SIZE.getSize());
	}

    public void display() {
        System.out.println("PersonBag:");
        for (int i = 0; i < nElems; i++) {
            System.out.println(arr[i]);
        }
        System.out.println();
    }
    
    public Person[] searchByMajor(Major major) {
        Person[] temp = new Person[nElems];
        int count = 0;

        for (int i = 0; i < nElems; i++) {
            Person p = arr[i];

            if (p instanceof Student s) {
                if (s.getMajor() == major) {
                    temp[count++] = s;
                }
            }
        }

        return Arrays.copyOf(temp, count);
    }
    
//    public void save() {
//        try (ObjectOutputStream oos =
//                new ObjectOutputStream(new FileOutputStream("data/PersonBagArr.dat"))) {
//
//            oos.writeObject(this);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//
//    public void load() {
//        try (ObjectInputStream ois =
//                new ObjectInputStream(new FileInputStream("data/PersonBagArr.dat"))) {
//
//            PersonBag loaded = (PersonBag) ois.readObject();
//            this.arr = loaded.arr;
//            this.nElems = loaded.nElems;
//
//            Person.setIdCount(loaded.nElems);
//
//        } catch (IOException | ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//    }
    
//	public void save() {
//		try {
//			FileOutputStream fos = new FileOutputStream("data/PersonBagArr.dat");
//			ObjectOutputStream oos = new ObjectOutputStream(fos);
//			oos.writeObject(this);
//			oos.close();
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
//	}
//	
//	public static PersonBag load() {
//		try {
//			File file = new File("data/PersonBagArr.dat");
//			if (file.exists()) {
//				FileInputStream fis = new FileInputStream("data/PersonBagArr.dat");
//				ObjectInputStream ois = new ObjectInputStream(fis);
//				PersonBag bag = ((PersonBag) (ois.readObject()));
//				ois.close();
//				return bag;
//			}
//		} catch (IOException | ClassNotFoundException e) {
//			e.printStackTrace();
//		}
//		return new PersonBag(Settings.MAX_PERSON_BAG_SIZE.getSize());
//	}
	
}