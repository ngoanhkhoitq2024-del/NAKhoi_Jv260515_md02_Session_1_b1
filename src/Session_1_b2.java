import java.util.Scanner;

public class Session_1_b2 {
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
            int tuTong = (a * d) + (b * c);
            int mauTong = b * d;

            // Xử lý chuẩn dấu trừ đưa lên tử nếu mẫu bị âm
            if (mauTong < 0) {
                tuTong = -tuTong;
                mauTong = -mauTong;
            }
            System.out.println("Kết quả: " + tuTong + "/" + mauTong);
        }
        sc.close();
    }
}