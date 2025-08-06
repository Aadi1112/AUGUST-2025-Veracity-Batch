package conditional;
import java.util.Scanner;
public class Demo {

	public static void main(String[] args) {
	   
		Scanner sc = new Scanner(System.in); 
		//Scanner class having methods to take the input from user/console
		//if we create the object of Scanner class then only we can call to that method
		int age;//I want to take this from user
		System.out.println("Enter Age : ");
		
		age=sc.nextInt();//this method is used to read int type of value
		
	   
		//float -> nextFloat()
		//String  ->next()
		//byte -> nextByte()
		//short -> nextShort()
		//long -> nextLong()
		//boolean -> nextBoolean()
		//double -> nextDouble()
		
		if(age < 18)
		{
			System.out.println("You are Minor");
		}
		
		if(age >= 18  && age <= 40)
		{
			System.out.println("You are Young");
			
		}
		if(age >40)
		{
			System.out.println("You are Old");	
		}
		
	}
}
