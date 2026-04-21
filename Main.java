import java.util.Random;

class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        int toss = rand.nextInt(2); // 0 or 1

        if (toss == 0) {
            System.out.println("You won the toss!");
            System.out.println("You play first.");
            System.out.println("Your symbol: X");
            System.out.println("Computer symbol: O");
        } else {
            System.out.println("Computer won the toss!");
            System.out.println("Computer plays first.");
            System.out.println("Your symbol: O");
            System.out.println("Computer symbol: X");
        }
    }
}