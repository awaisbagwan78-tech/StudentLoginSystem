package com.College;

public class LoginService {
	
	String correctUsername = "admin";
	String correctPassword = "1234";
	
	public void login(String username, String password, int age) throws InvalidAgeException {
		
		if(username == null || password == null) {
			throw new NullPointerException("Username or Password is Null !");
		}
		if(!password.equals(correctPassword)){
			throw new IllegalArgumentException("Invlid password");
		}
		if(age < 18) {
			throw new InvalidAgeException("Age must be greter than 18+");
		}
		if(username.equals(correctUsername)) {
			System.out.print("Login successfull");
		}else {
			System.out.println("Invalid username");
		}
		
		
		
	}
	

}
