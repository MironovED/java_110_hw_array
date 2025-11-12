import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] products = {"Хлеб", "Яблоки", "Молоко" };
        int[] prices = {100, 200, 300};

        System.out.println("Доступно к продаже:");
        for (int i = 0; i < products.length; i++) {
            System.out.println((i + 1) + ". " + products[i] + " по цене: " + prices[i] + " руб.");
        }

        int sumProducts = 0;
        int[] bucket = new int[3];
        while (true) {
            int productNumber = 0;
            int productCount = 0;

            System.out.println("Выберите товар и количество или введите end");
            String inputString = scanner.nextLine();
            if (inputString.equals("end")) {
                System.out.println("Ваша корзина:");
                for (int i = 0; i < bucket.length; i++) {
                    if (!(bucket[i] == 0)) {
                        System.out.println(products[i] + " "
                                + bucket[i] + " шт " + prices[i] + " руб/шт " + bucket[i] * prices[i] + " руб в сумме");
                    }
                    sumProducts = sumProducts + bucket[i] * prices[i];
                }
                System.out.println("Итого " + sumProducts + " руб");
                break;
            }
            String[] split = inputString.split(" ");
            productNumber = Integer.parseInt(split[0]);
            productCount = Integer.parseInt(split[1]);

            switch (productNumber) {
                case 1:
                    bucket[0] = bucket[0] + productCount;
                    break;
                case 2:
                    bucket[1] = bucket[1] + productCount;
                    break;
                case 3:
                    bucket[2] = bucket[2] + productCount;
                    break;
            }
        }
    }
}