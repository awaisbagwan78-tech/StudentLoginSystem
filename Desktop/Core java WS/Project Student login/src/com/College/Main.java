package com.College;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		LoginService service = new LoginService();

		try {
			System.out.print("Enter the Username: ");
			String username = sc.nextLine();
			System.out.print("Enter the Password: ");
			String password = sc.nextLine();
			System.out.print("Enter the Age: ");
			int age = sc.nextInt();

			service.login(username, password, age);

		} catch (InputMismatchException e) {
			System.out.println("Age must be number");
		} catch (InvalidAgeException e) {
			System.out.println(e.getMessage());
		} catch (NullPointerException e) {
			System.out.println(e.getMessage());
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		} catch (Exception e) {
			System.out.println("Something wrong");
		}
		sc.close();
	}
}
