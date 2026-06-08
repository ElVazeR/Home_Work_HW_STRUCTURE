import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите цену товара в рублях");
        int price = scanner.nextInt();
        System.out.println("Введите размер товара в КГ");
        int weight = scanner.nextInt();
        System.out.println("Итоговая сумма пошлины " + Poshlina(price,weight));
    }
    public static int Poshlina(int num1, int num2){
        int result = (num1 / 100 ) + (100 * num2);
        return  result;
    }

}