package com.collegeDB;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.println("Enter the username: ");
			String username = sc.nextLine();
			System.out.println("Enter the password: ");
			String password = sc.nextLine();
			System.out.println("Enter the Age: ");
			int age = sc.nextInt();
			
			User user = new User(username, password, age);

			LoginService service = new LoginService();
			service.login(user);
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		sc.close();
	}

}
