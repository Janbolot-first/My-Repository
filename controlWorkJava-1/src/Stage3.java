import java.util.Random;
import java.util.Scanner;

public class Stage3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rnd = new Random();

        System.out.println("--- Start game ---\n");

        int[] uPred = new int[3];
        int[] uDice = new int[3];
        int[] uRes = new int[3];
        int[] cPred = new int[3];
        int[] cDice = new int[3];
        int[] cRes = new int[3];

        int totalU = 0;
        int totalC = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("=== Round " + (i + 1) + " ===");

            System.out.print("Predict amount of points (2..12): ");
            uPred[i] = scanner.nextInt();

            System.out.println("User rolls the dices...");
            int u1 = rollTheDice();
            int u2 = rollTheDice();
            printDice(u1);
            printDice(u2);
            uDice[i] = u1 + u2;
            uRes[i] = uDice[i] - Math.abs(uDice[i] - uPred[i]) * 2;
            totalU += uRes[i];

            System.out.println("On the dice fell " + uDice[i] + " points.");
            System.out.println("Result is " + uDice[i] + "-abs(" + uDice[i] + "-" + uPred[i] + ")*2: " + uRes[i] + " points\n");

            cPred[i] = rnd.nextInt(11) + 2;
            System.out.println("Computer predicted " + cPred[i] + " points.");
            System.out.println("Computer rolls the dices...");
            int c1 = rollTheDice();
            int c2 = rollTheDice();
            printDice(c1);
            printDice(c2);
            cDice[i] = c1 + c2;
            cRes[i] = cDice[i] - Math.abs(cDice[i] - cPred[i]) * 2;
            totalC += cRes[i];

            System.out.println("On the dice fell " + cDice[i] + " points.");
            System.out.println("Result is " + cDice[i] + "-abs(" + cDice[i] + "-" + cPred[i] + ")*2: " + cRes[i] + " points\n");

            System.out.println("--------- Current score ---------");
            System.out.printf("User:     %3d points\n", totalU);
            System.out.printf("Computer: %3d points\n", totalC);
            int diff = totalU - totalC;
            if (diff > 0) {
                System.out.println("User is ahead by " + diff + " points!");
            } else if (diff < 0) {
                System.out.println("Computer is ahead by " + Math.abs(diff) + " points!");
            } else {
                System.out.println("Scores are currently tied!");
            }
            System.out.println("---------------------------------\n");
        }

        printTable(uPred, uDice, uRes, cPred, cDice, cRes, totalU, totalC);
    }

    public static void printTable(int[] up, int[] ud, int[] ur, int[] cp, int[] cd, int[] cr, int tu, int tc) {
        System.out.println("------------- Finish game -------------");
        System.out.printf(" Round | %-16s | %-16s%n", "User", "Computer");
        System.out.println("-------+------------------+------------------");
        for (int i = 0; i < 3; i++) {
            System.out.printf(" - %d - | Predicted: %4d | Predicted: %4d%n", (i + 1), up[i], cp[i]);
            System.out.printf("       | Dice:      %4d | Dice:      %4d%n", ud[i], cd[i]);
            System.out.printf("       | Result:    %4d | Result:    %4d%n", ur[i], cr[i]);
            System.out.println("-------+------------------+------------------");
        }
        System.out.printf(" Total | Points:    %4d | Points:    %4d%n", tu, tc);
        System.out.println("---------------------------------------");

        int diff = tu - tc;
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