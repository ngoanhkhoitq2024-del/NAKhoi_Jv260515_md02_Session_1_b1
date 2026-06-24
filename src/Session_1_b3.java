import java.util.Scanner;

public class Session_1_b3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập tử số (a): ");
        int a = scanner.nextInt();
        System.out.print("Nhập mẫu số (b): ");
        int b = scanner.nextInt();

        System.out.print("Nhập tử số (c): ");
        int c = scanner.nextInt();
        System.out.print("Nhập mẫu số (d): ");
        int d = scanner.nextInt();

        // Tính toán theo công thức: (a*d + b*c) / (b*d)
        int tuSoKetQua = a * d + b * c;
        int mauSoKetQua = b * d;

        System.out.println("Kết quả: " + tuSoKetQua + "/" + mauSoKetQua);
        scanner.close();
    }
}