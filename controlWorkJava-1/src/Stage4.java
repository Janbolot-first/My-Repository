import java.util.Random;
import java.util.Scanner;

public class Stage4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean loop = true;

        while (loop) {
            runGame(scanner);
            System.out.print("\nDo you want to play one more time (Y/N): ");
            String ans = scanner.next().trim();
            if (!ans.equalsIgnoreCase("Y")) {
                loop = false;
                System.out.println("Game over.");
            }
        }
    }

    public static void runGame(Scanner scanner) {
        Random rnd = new Random();
        System.out.println("--- Start game ---\n");

        int[] uPred = new int[3];
        int[] uDice = new int[3];
        int[] uRes = new int[3];
        int[] uPen = new int[3];

        int[] cPred = new int[3];
        int[] cDice = new int[3];
        int[] cRes = new int[3];
        int[] cPen = new int[3];

        int totalU = 0;
        int totalC = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("=== Round " + (i + 1) + " ===");

            System.out.print("Predict amount of points (2..12): ");
            uPred[i] = scanner.nextInt();

            System.out.print("Do you want to cheat? (Y/N): ");
            String cheat = scanner.next().trim();

            boolean userCheatOk = false;
            if (cheat.equalsIgnoreCase("Y")) {
                int chance = (i == 0) ? 2 : (i == 1 ? 4 : 6);
                if (rnd.nextInt(chance) == 0) {
                    userCheatOk = true;
                }
            }

            int u1, u2;
            if (userCheatOk) {
                System.out.println("User successfully cheated!");
                int[] d = getDiceForSum(uPred[i], rnd);
                u1 = d[0];
                u2 = d[1];
            } else {
                if (cheat.equalsIgnoreCase("Y")) {
                    System.out.println("User cheat failed! Penalty -10 points applied.");
                    uPen[i] = 10;
                }
                System.out.println("User rolls the dices...");
                u1 = rollTheDice(rnd);
                u2 = rollTheDice(rnd);
            }

            printDice(u1);
            printDice(u2);
            uDice[i] = u1 + u2;

            int rawU = uDice[i] - Math.abs(uDice[i] - uPred[i]) * 2;
            uRes[i] = rawU - uPen[i];
            totalU += uRes[i];

            System.out.println("On the dice fell " + uDice[i] + " points.");
            System.out.println("Result is " + uDice[i] + "-abs(" + uDice[i] + "-" + uPred[i] + ")*2 - penalty(" + uPen[i] + "): " + uRes[i] + " points\n");

            cPred[i] = rnd.nextInt(11) + 2;

            boolean compWantsToCheat = false;
            int diffSoFar = totalU - totalC;

            if (i == 0) {
                if (rnd.nextInt(5) + 1 == 1) compWantsToCheat = true;
            } else {
                if (diffSoFar > 15) {
                    if (rnd.nextInt(5) + 1 <= 4) compWantsToCheat = true;
                } else if (diffSoFar > 5) {
                    if (rnd.nextInt(5) + 1 <= 3) compWantsToCheat = true;
                } else {
                    if (rnd.nextInt(5) + 1 <= 2) compWantsToCheat = true;
                }
            }

            boolean compCheatOk = false;
            if (compWantsToCheat) {
                int chance = (i == 0) ? 2 : (i == 1 ? 4 : 6);
                if (rnd.nextInt(chance) == 0) {
                    compCheatOk = true;
                }
            }

            int c1, c2;
            if (compCheatOk) {
                System.out.println("Computer predicted " + cPred[i] + " points. Computer successfully cheated.");
                int[] d = getDiceForSum(cPred[i], rnd);
                c1 = d[0];
                c2 = d[1];
            } else {
                if (compWantsToCheat) {
                    System.out.println("Computer tried to cheat and failed! Penalty -10 points applied.");
                    cPen[i] = 10;
                }
                System.out.println("Computer predicted " + cPred[i] + " points. Computer rolls the dice:");
                c1 = rollTheDice(rnd);
                c2 = rollTheDice(rnd);
            }

            printDice(c1);
            printDice(c2);
            cDice[i] = c1 + c2;

            int rawC = cDice[i] - Math.abs(cDice[i] - cPred[i]) * 2;
            cRes[i] = rawC - cPen[i];
            totalC += cRes[i];

            System.out.println("On the dice fell " + cDice[i] + " points.");
            System.out.println("Result is " + cDice[i] + "-abs(" + cDice[i] + "-" + cPred[i] + ")*2 - penalty(" + cPen[i] + "): " + cRes[i] + " points\n");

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

        printTable(uPred, uDice, uRes, uPen, cPred, cDice, cRes, cPen, totalU, totalC);
    }

    public static int[] getDiceForSum(int target, Random rnd) {
        int d1, d2;
        do {
            d1 = rnd.nextInt(6) + 1;
            d2 = target - d1;
        } while (d2 < 1 || d2 > 6);
        return new int[]{d1, d2};
    }

    public static void printTable(int[] up, int[] ud, int[] ur, int[] upen, int[] cp, int[] cd, int[] cr, int[] cpen, int tu, int tc) {
        System.out.println("------------- Finish game -------------");
        System.out.printf(" Round | %-16s | %-16s%n", "User", "Computer");
        System.out.println("-------+------------------+------------------");
        for (int i = 0; i < 3; i++) {
            System.out.printf(" - %d - | Predicted: %4d | Predicted: %4d%n", (i + 1), up[i], cp[i]);
            System.out.printf("       | Dice:      %4d | Dice:      %4d%n", ud[i], cd[i]);
            System.out.printf("       | Result:    %4d | Result:    %4d%n", ur[i], cr[i]);
            if (upen[i] > 0 || cpen[i] > 0) {
                System.out.printf("       | Penalty:   %4d | Penalty:   %4d%n", upen[i], cpen[i]);
            }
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

    public static int rollTheDice(Random rnd) {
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