package collections;

import java.util.ArrayList;

public class Products {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Product> p = new ArrayList<>();
		
		p.add(new Product(1,"watch",5,120.00));
		p.add(new Product(1,"bottle",10,520.00));
		p.add(new Product(1,"fan",5,200.00));
		p.add(new Product(1,"chair",20,700.00));
		p.add(new Product(1,"fan",5,300.00));
		
		for(Product pro:p) {
			System.out.println(pro);
		}

	}

}
