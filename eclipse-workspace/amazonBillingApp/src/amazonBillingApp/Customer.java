package amazonBillingApp;

public class Customer {
	int id;
	String name;
	int age;
	
	void register(int a, String b, int c) {
		id = a;
		name = b;
		age = c;
		System.out.println(name + ">> Register successful!!!!!!!!!!\n");
	}
	
	void viewDetails() {
		System.out.println("\nCustomer information");
		System.out.println("ID: " + id);
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
	}
	
	
}
