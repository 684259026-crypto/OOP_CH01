package lab4;

public class StudentDemo {
    public static void main(String[] args) {
        Student student = new Student();
        student.name = "nantawat";
        student.score = 85;
        student.displayInfo();

        Student student2 = new Student();
        student2.name = "was";
        student2.score = 85;
        student2.displayInfo();

        Student student3 = new Student();
        student3.name = "nic";
        student3.score = 60;
        student.displayInfo();
    }
}
