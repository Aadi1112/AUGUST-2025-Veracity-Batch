package conditional;

import java.util.Scanner;

public class IFELSE {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Username");
		
		String username;
		
		username=sc.next();
		
		System.out.println("Enter Password");
		
		String password;
		
		password=sc.next();
		
		if(!username.equals("Ram") && !password.equals("1212"))
		{
			System.out.println("Both are incorrect");
			return;//return is used stop the execution  of method
		}
		
		if(!username.equals("Ram"))
		{
			System.out.println("Username is Incorrect");
		}
		
		if(!password.equals("1212"))
		{
			System.out.println("Password is incorrect");
		}
		
		
		
		if(username.equals("Ram") && password.equals("1212"))
		{
			System.out.println("Login Success...Welcome ="+username);
		}
		
		
//		if(username.equals("Ram") && password.equals("1212"))
//		{
//			System.out.println("Login Success : Welcome : "+username);
//		}
//		else
//		{
//			System.out.println("Login Failed");
//		}

	}
}
