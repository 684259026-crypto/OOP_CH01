public class index {
    public static void main(String[] args) {

        String name = "nantawat";
        int midtrem = 50;
        int finaltrem = 50;

        int sum = midtrem + finaltrem;
        System.out.println(sum + "คะเเนน");

        if (sum >= 80) {
            System.out.println(name + "ได้เกรด D");
        } else if (sum >= 70) {
            System.out.println(name + "ได้เกรด C");
        } else if (sum >= 60) {
            System.out.println(name + "ได้เกรด B");
        } else if (sum >= 50) {
            System.out.println(name + "ได้เกรด A");
        } else {
            System.out.println(name + "ได้เกรด F");

        }

    }
}