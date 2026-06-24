import java.util.Scanner;

public class Session_1_b2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Khai báo và nhập giá trị cho 2 biến int
        System.out.print("Nhập số thứ nhất (firstNumber): ");
        int firstNumber = scanner.nextInt();
        System.out.print("Nhập số thứ hai (secondNumber): ");
        int secondNumber = scanner.nextInt();

        // Thực hiện các phép toán
        int sum = firstNumber + secondNumber;
        int diff = firstNumber - secondNumber;
        int product = firstNumber * secondNumber;
        int quotient = firstNumber / secondNumber;
        int remainder = firstNumber % secondNumber;

        // In kết quả
        System.out.println("\n--- Kết quả ---");
        System.out.println("firstNumber = " + firstNumber);
        System.out.println("secondNumber = " + secondNumber);
        System.out.println("Tổng = " + sum);
        System.out.println("Hiệu = " + diff);
        System.out.println("Tích = " + product);
        System.out.println("Thương = " + quotient);
        System.out.println("Phần dư = " + remainder);

        scanner.close();
    }
}