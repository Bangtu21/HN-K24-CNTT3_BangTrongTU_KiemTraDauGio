package kiemTraDauGio;

import java.util.List;

public class DigitalProduct extends Product {

    private int MB;

    public DigitalProduct(String id, String name, double price, int MB) {
        super(id, name, price);
        this.MB = MB;
    }

    public int getMB() {
        return MB;
    }

    public void setMB(int MB) {
        this.MB = MB;
    }

    public void displayInfor(List<Product> products) {
        for (Product product : products) {
            System.out.println(product.toString());
        }
    };
}
