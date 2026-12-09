import java.util.Random;
import java.util.Scanner;

public class Stage2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rnd = new Random();

        System.out.println("--- Start game ---\n");

        System.out.print("Predict amount of points (2..12): ");
        int userPredicted = scanner.nextInt();

        System.out.println("User rolls the dices...");
        int u1 = rollTheDice();
        int u2 = rollTheDice();
        printDice(u1);
        printDice(u2);
        int userSum = u1 + u2;

        int userResult = userSum - Math.abs(userSum - userPredicted) * 2;
        System.out.println("On the dice fell " + userSum + " points.");
        System.out.println("Result is " + userSum + "-abs(" + userSum + "-" + userPredicted + ")*2: " + userResult + " points\n");

        int compPredicted = rnd.nextInt(11) + 2;
        System.out.println("Computer predicted " + compPredicted + " points.");
        System.out.println("Computer rolls the dices...");
        int c1 = rollTheDice();
        int c2 = rollTheDice();
        printDice(c1);
        printDice(c2);
        int compSum = c1 + c2;

        int compResult = compSum - Math.abs(compSum - compPredicted) * 2;
        System.out.println("On the dice fell " + compSum + " points.");
        System.out.println("Result is " + compSum + "-abs(" + compSum + "-" + compPredicted + ")*2: " + compResult + " points\n");

        int diff = userResult - compResult;
        if (diff > 0) {
            System.out.println("Users win " + diff + " points more. Congratulations!");
        } else if (diff < 0) {
            System.out.println("Computer wins " + Math.abs(diff) + " points more!");
        } else {
            System.out.println("It's a tie!");
        }
    }

    public static int rollTheDice() {
        Random rnd = new Random();
        return rnd.nextInt(6) + 1;
    }

    public static void printDice(int val) {
        System.out.println("+-------+");
        switch (val) {
            case 1:
                System.out.println("|       |");
                System.out.println("|   #   |");
                System.out.println("|       |");
                break;
            case 2:
                System.out.println("| #     |");
                System.out.println("|       |");
                System.out.println("|     # |");
                break;
            case 3:
                System.out.println("| #     |");
                System.out.println("|   #   |");
                System.out.println("|     # |");
                break;
            case 4:
                System.out.println("| #   # |");
                System.out.println("|       |");
                System.out.println("| #   # |");
                break;
            case 5:
                System.out.println("| #   # |");
                System.out.println("|   #   |");
                System.out.println("| #   # |");
                break;
            case 6:
                System.out.println("| #   # |");
                System.out.println("| #   # |");
                System.out.println("| #   # |");
                break;
        }
        System.out.println("+-------+");
    }
}