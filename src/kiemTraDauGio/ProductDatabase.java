package kiemTraDauGio;

import java.util.ArrayList;
import java.util.List;

public class ProductDatabase {
    List<Product> products =  new ArrayList<>();

    public void addProducts(Product product){
        products.add(product);
    }

    public void showProducts(){
        for(Product product:products){
            System.out.println(product);
        }
    }
}
