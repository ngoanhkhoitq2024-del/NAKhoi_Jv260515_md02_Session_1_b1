import java.util.Scanner;

public class Practice02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- 1. NHẬP THÔNG TIN SÁCH ---
        System.out.print("Nhập mã sách: ");
        String maSach = sc.nextLine();

        System.out.print("Nhập tên sách: ");
        String tenSach = sc.nextLine();

        System.out.print("Nhập số trang: ");
        int soTrang = sc.nextInt();

        System.out.print("Nhập giá nhập (USD): ");
        double giaNhap = sc.nextDouble();

        System.out.print("Nhập giá xuất (USD): ");
        double giaXuat = sc.nextDouble();

        System.out.print("Nhập trạng thái (true - Hoạt động / false - Không hoạt động): ");
        boolean status = sc.nextBoolean();

        // --- 2. TÍNH TOÁN ---
        double loiNhuan = giaXuat - giaNhap;

        // Sử dụng toán tử 3 ngôi để chuyển đổi trạng thái boolean thành chuỗi hiển thị
        String chuoiTrangThai = status ? "Hoạt động" : "Không hoạt động";

        // --- 3. IN THÔNG TIN THEO ĐỊNH DẠNG ---
        System.out.println("\n--- THÔNG TIN SÁCH ---");
        System.out.printf("Mã sách: %s - Tên sách: %s - Số Trang: %d\n", maSach, tenSach, soTrang);
        System.out.printf("Giá nhập: %f USD - Giá xuất: %.1f USD - Lợi nhuận: %f USD\n", giaNhap, giaXuat, loiNhuan);
        System.out.printf("Trạng thái: %s\n", chuoiTrangThai);

        sc.close();
    }
}