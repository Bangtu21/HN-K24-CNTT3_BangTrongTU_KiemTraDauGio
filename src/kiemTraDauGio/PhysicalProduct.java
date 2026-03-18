package kiemTraDauGio;

import java.util.List;

public class PhysicalProduct extends Product {
    private int weight;

    public PhysicalProduct(String id, String name, double price, int weight) {
        super(id, name, price);
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public void displayInfor(List<Product> products){
        for (Product p : products){
            System.out.println(p.toString());
        }
    }
}
