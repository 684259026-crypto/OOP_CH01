public class index {
    public static void main(String[] args) {

        class studen {
            String name;

            double score;

            String calculateGrade() {
                if (score >= 80)
                    return "A";
                else if (score >= 70)
                    return "B";
                else if (score >= 60)
                    return "c";
                else if (score >= 50)
                    return "d";
                else
                    return "F";

            }

        }
        studen student1 = new studen();
        student1.name = "nantawat";
        student1.score = 85;

        System.err.println(student1.name);
        System.err.println("ได้คะแนน" + student1.score);
        System.err.println("ได้เกรด" + student1.calculateGrade());

        studen student2 = new studen();
        student2.name = "was";
        student2.score = 22;
        System.err.println(student2.name);
        System.err.println("ได้คะแนน" + student2.score);
        System.err.println("ได้เกรด" + student2.calculateGrade());

        studen student3 = new studen();
        student3.name = "nic";
        student3.score = 55;

        System.err.println(student3.name);
        System.err.println("ได้คะแนน" + student3.score);
        System.err.println("ได้เกรด" + student3.calculateGrade());

    }
}