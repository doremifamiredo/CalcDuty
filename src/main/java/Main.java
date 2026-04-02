import java.util.Scanner;

import static ru.netology.service.CustomsService.calculateCustoms;

public class Main {
    public static void main(String[] args) {
        boolean cont = true;
        do {
            Scanner scannerInt = new Scanner(System.in);
            Scanner scannerStr = new Scanner(System.in);
            System.out.print("Введите цену товара (в руб.): ");
            int price = scannerInt.nextInt();
            System.out.print("Введите вес товара (в кг.): ");
            int weight = scannerInt.nextInt();
            int duty = calculateCustoms(price, weight);
            System.out.println("Размер пошлины (в руб.) составит: " + duty);
            System.out.print("Рассчитать ещё одну пошлину? (y/n) ");
            String answer = scannerStr.nextLine();
            System.out.println("=======");
            if (!answer.equals("y")) cont = false;
        } while (cont);
    }
}