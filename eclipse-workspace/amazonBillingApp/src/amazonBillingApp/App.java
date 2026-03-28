package amazonBillingApp;

public class App {

	public static void main(String[] args) {
		Customer cust1 = new Customer();
		cust1.register(101,"Awais Bagawan",21);
		
		System.out.println("1.Customer ---c1 -->");
		cust1.viewDetails();
		
		System.out.println("2.Product added into Cart ");
		
		Product p1 = new Product();
		p1.addProduct(1,"Pen",15);
		
		Product p2 = new Product();
		p2.addProduct(2,"Mobile",300000);
		
		Product p3 = new Product();
		p3.addProduct(3,"Shirt",450);
		
		System.out.println("2.A>>---p1\nB>>---p2\nC>>");
		p1.viewDetails();
		p2.viewDetails();
		p3.viewDetails();
		
		Order o1c1 = new Order();
		double o1c1Bill = o1c1.totalBill(p1,p2,p3);
		System.out.println("Total bill : " + o1c1Bill);
	}

}
