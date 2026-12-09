import java.util.Random;

public class Stage1 {
    public static void main(String[] args) {
        System.out.println("--- Тест кубиков ---");
        int d1 = rollTheDice();
        int d2 = rollTheDice();
        printDice(d1);
        printDice(d2);
        System.out.println("Сумма: " + (d1 + d2));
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