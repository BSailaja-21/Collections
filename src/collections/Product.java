package collections;

public class Product {
	int id;
	String name;
	int quantity;
	double price;
	Product(int id,String name,int quantity,double price){
		this.id=id;
		this.name=name;
		this.quantity=quantity;
		this.price =price;
	}
	public String toString() {
		return "[id=" + id + ",name=" + name +",quantity=" + quantity +",price=" + price +"]";
	}

	
}
