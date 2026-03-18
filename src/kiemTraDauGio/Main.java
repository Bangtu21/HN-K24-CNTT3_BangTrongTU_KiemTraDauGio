package kiemTraDauGio;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("""
                    ---------------Quản Lý Sản Phẩm---------------
                    1. Thêm sản phẩm mới
                    2. Xem danh sách sản phẩm
                    3. Cập nhật thông tin sản phẩm
                    4. Xoá sản phẩm
                    5. Thoát
                    ----------------------------------------------
                    """);
            System.out.printf("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Physical Product | Digital Product");
                    System.out.printf("Bạn muốn chọn sản phẩm nào: ");
                    String type = sc.nextLine();
                    ProductFactory.createProduct(type);
                    break;
                case 2:
                    break;
                case 3:break;
                case 4:break;
                case 5:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Hãy chọn lại");
                    break;
            }
        }while(choice!=5);
    }
}
