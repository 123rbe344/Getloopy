import java.util.Random;
import java.util.Scanner;
public class Task8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        String choice = "y";
        while (choice.equalsIgnoreCase("y")) {
            int roll = 0;
            int die1, die2, die3;
            System.out.println("Roll Die1 Die2 Die3 Sum");
            System.out.println("------------------------------------");
            do {
                roll++;
                die1 = rand.nextInt(6) + 1;
                die2 = rand.nextInt(6) + 1;
                die3 = rand.nextInt(6) + 1;
                int sum = die1 + die2 + die3;
                System.out.printf("%d\t%d\t%d\t%d\t%d\n",
                        roll, die1, die2, die3, sum);
            } while (!(die1 == die2 && die2 == die3));

            System.out.println("Triple rolled!");
            System.out.print("again? (y/n) -->");
            choice = input.next();
        }
    }
}
