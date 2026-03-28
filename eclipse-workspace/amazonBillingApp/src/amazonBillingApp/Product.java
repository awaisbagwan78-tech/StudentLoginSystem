package amazonBillingApp;

public class Product {
	int pid;
	String pname;
	double price;
	
	void addProduct(int a, String b, double c) {
		pid = a;
		pname = b;
		price = c;
	}
	
	void viewDetails() {
		System.out.println("***Product Details***");
		System.out.println("P-ID : "  + pid);
		System.out.println("P-Name : " + pname);
		System.out.println("Price : " + price);
	}
	
}
