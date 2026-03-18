package kiemTraDauGio;

import java.util.Scanner;

public class ProductFactory {
    public static Product createProduct(String type){
        Scanner sc = new Scanner(System.in);
        if (type.equalsIgnoreCase("Physical Product")){
            System.out.printf("Nhập id: ");
            String id = sc.nextLine();
            System.out.printf("Nhập tên sản phẩm: ");
            String name = sc.nextLine();
            System.out.printf("Nhập giá sản phẩm: ");
            double salary = Double.parseDouble(sc.nextLine());
            System.out.printf("Nhập trọng lượng: ");
            int weight = Integer.parseInt(sc.nextLine());
            System.out.println("Tạo Physical Product thành công");
            return new PhysicalProduct(id, name, salary,  weight);
        }
        if (type.equalsIgnoreCase("DigitalProduct")){
            System.out.printf("Nhập id: ");
            String id = sc.nextLine();
            System.out.printf("Nhập tên sản phẩm: ");
            String name = sc.nextLine();
            System.out.printf("Nhập giá sản phẩm: ");
            double salary = Double.parseDouble(sc.nextLine());
            System.out.printf("Nhập dung lượng: ");
            int MB = Integer.parseInt(sc.nextLine());
            System.out.println("Tạo Digital Product thành công");
            return new DigitalProduct(id, name, salary, MB);
        }
        return null;
    }
}
