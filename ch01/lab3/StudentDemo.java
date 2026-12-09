public class StudentDemo {
    public static void main(String[] args) {

        Student student1 = new Student();
        student1.name = "nantawat";
        student1.score = 85;

        System.err.println(student1.name);
        System.err.println("ได้คะแนน" + student1.score);
        System.err.println("ได้เกรด" + student1.calculateGrade());

        Student student2 = new Student();
        student2.name = "was    ";
        student2.score = 60;

        System.err.println(student2.name);
        System.err.println("ได้คะแนน" + student2.score);
        System.err.println("ได้เกรด" + student2.calculateGrade());

        Student student3 = new Student();
        student3.name = "nic";
        student3.score = 50;

        System.err.println(student3.name);
        System.err.println("ได้คะแนน" + student3.score);
        System.err.println("ได้เกรด" + student3.calculateGrade());
    }
}
