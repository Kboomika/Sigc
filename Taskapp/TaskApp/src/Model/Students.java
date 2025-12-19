package Model;

public  class Students extends User {
	private String course;
	public String getCourse() {
		
		return course;	
		
	}
	public void SetCourse(String course) {
		this.course=course;
		
	}
	public void display() {
		System.out.println("Student Id : "+getId() +"Student Name : "+getName() +"Student Corse :"+getCourse());
	}

}
