import java.util.Scanner;

public class Session_1_b3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập tử số (a): ");
        int a = sc.nextInt();
        System.out.print("Nhập mẫu số (b): ");
        int b = sc.nextInt();

        System.out.print("Nhập tử số (c): ");
        int c = sc.nextInt();
        System.out.print("Nhập mẫu số (d): ");
        int d = sc.nextInt();

        if (b == 0 || d == 0) {
            System.out.println("Mẫu số phải khác 0!");
        } else {
            int TongTu = (a * d) + (b * c);
            int TongMau = b * d;

            if (TongMau < 0) {
                TongTu = -TongTu;
                TongMau = -TongMau;
            }
            System.out.println("Kết quả: " + TongTu + "/" + TongMau);
        }
        sc.close();
    }
}