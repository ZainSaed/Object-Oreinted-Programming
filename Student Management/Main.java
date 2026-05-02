package students_management;

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student();
        s1.name = "Zain";
        s1.semester = 2;
        s1.roll_no = 1398;
        s1.CGPA = 3.7;
        s1.view_details();

        Student s2 = new Student();
        s2.name = "Zarrar";
        s2.semester = 5;
        s2.roll_no = 1000;
        s2.CGPA = 3.2;
        s2.view_details();
    }
}
