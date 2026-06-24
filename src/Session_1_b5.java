import java.util.Scanner;

public class Session_1_b5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập cân nặng(kg): ");
        double weigh = scanner.nextDouble();
        System.out.print("Nhập chiều cao (m): ");
        double high = scanner.nextDouble();
        // Tính BMI
        double bmi = weigh / (high * high);

        System.out.printf("Chỉ số BMI = %.2f\n", bmi);
        scanner.close();
    }
}