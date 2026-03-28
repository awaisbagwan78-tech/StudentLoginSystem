package amazonBillingApp;

public class Order {
	
	double totalBill;
	
	double totalBill(Product p1, Product p2, Product p3) {
		totalBill = p1.price + p2.price + p3.price;
		return totalBill;
	}
}
