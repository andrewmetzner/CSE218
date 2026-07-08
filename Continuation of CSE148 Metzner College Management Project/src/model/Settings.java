package model;

public enum Settings {
	MAX_COURSE_BAG_SIZE(1000), MAX_TEXTBOOK_SIZE(3000), MAX_CLASSROOM_SIZE(100), MAX_PERSON_BAG_SIZE(20000);
	
	private int size;
	
	Settings(int size) {
		this.size = size;
	}
	
	public int getSize() {
		return size;
	}
	
//	public void setSize(int size) {
//		this.size = size;
//	}
	
}
