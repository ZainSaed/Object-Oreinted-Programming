package Manager;

public class Student {
	private int studentId;
	private String name;
	private int semester;
	private double cgpa;
	static int totalStudents;
	Student(int studentId, String name, int semester, double cgpa){
		this.studentId = studentId;
		this.name = name;
		this.semester = semester;
		this.cgpa = cgpa;
		totalStudents++;
	}
	int getStudentId() {
		return studentId;
		}
	
	void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	String getname() {
		return name;
		}
	
	void setname(String name) {
		this.name = name;
	}

	int getsemester() {
		return semester;
		}
	
	void setSemester(int semester) {
		this.semester = semester;
	}

	double getcgpa() {
		return cgpa;
		}
	
	void setcgpa(double cgpa) {
		this.cgpa = cgpa;
	}
	public static void displayTotalStudents(){
		System.out.println("Total Students Enrolled : "+totalStudents);
	}
	public void displayStudentInfo() {
		System.out.println("Student Id = "+studentId+", Name = "+name+", Semester = "+semester+", CGPA = "+cgpa);
	}
	public void updateCGPA(double newCgpa){
		cgpa = newCgpa;
	}

}
