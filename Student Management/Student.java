package students_management;


public class Student {
    public String name;
    public int semester;
    public int roll_no;
    public double CGPA;

    void view_details() {
        System.out.println("Name = " + name +
                ", Semester = " + semester +
                ", Roll no = " + roll_no +
                ", CGPA = " + CGPA);
    }
}