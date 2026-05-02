package Manager;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student(1398,"Zain",2,3.7);
		s1.displayStudentInfo();
		Student s2 = new Student(1395,"Sami",2,3.91);
		s2.setcgpa(3.5);
		s2.displayStudentInfo();
		Student s3 = new Student(1397,"Awais",2,3.9);
		s2.setcgpa(3.5);
		s2.getcgpa();
		s3.displayStudentInfo();
		Student.displayTotalStudents();
	}
}
