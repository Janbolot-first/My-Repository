import storage.Product;
import storage.ProductStorage;

import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductStorage storage = new ProductStorage("src/products.json");
        Product[] products = storage.getGoods();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n#  | ID       | Name");
            System.out.println("------------------------------------------");
            for (int i = 0; i < products.length; i++) {
                System.out.printf("%-1d | %-10s | %s%n", (i + 1), products[i].getId(), products[i].getName());
            }

            System.out.print("\nВведите порядковый номер товара (или 0 для выхода): ");
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число.");
                continue;
            }

            if (choice == 0) {
                System.out.println("Работа завершена.");
                break;
            }

            if (choice < 1 || choice > products.length) {
                System.out.println("Ошибка: товара с таким порядковым номером нет.");
                continue;
            }

            Product selected = products[choice - 1];
            boolean returnToProductsMenu = false;

            while (!returnToProductsMenu) {
                printProductCard(selected);
                printActionMenu();

                int action;
                try {
                    action = Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка: введите цифру от 1 до 6.");
                    continue;
                }

                String beforeState = selected.getState();
                double beforePrice = selected.getPrice();
                String beforeCode = selected.getHonoraryCode();

                switch (action) {
                    case 1 -> selected.startSale();
                    case 2 -> selected.raisePrice();
                    case 3 -> selected.giveToTheWinner();
                    case 4 -> selected.withdraw();
                    case 5 -> {
                    }
                    case 6 -> returnToProductsMenu = true;
                    default -> System.out.println("Ошибка: выберите действие от 1 до 6.");
                }

                boolean changed = !Objects.equals(beforeState, selected.getState())
                        || Double.compare(beforePrice, selected.getPrice()) != 0
                        || !Objects.equals(beforeCode, selected.getHonoraryCode());

                if (changed) {
                    storage.saveToFile();
                }
            }
        }
    }

    private static void printProductCard(Product product) {
        System.out.println("\nID       | Name                     | State      | Price      | Code");
        System.out.println("-------------------------------------------------------------------------------");
        System.out.println(product);
    }

    private static void printActionMenu() {
        System.out.println("\nВыберите действие:");
        System.out.println("1. Выставить на аукцион");
        System.out.println("2. Поднять цену");
        System.out.println("3. Выдать победителю");
        System.out.println("4. Снять с торгов");
        System.out.println("5. Отобразить информацию о товаре");
        System.out.println("6. Вернуться в меню товаров");
        System.out.print("Ваш выбор: ");
    }
}