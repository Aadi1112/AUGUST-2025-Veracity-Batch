package conditional;

import java.util.Scanner;

public class ElseIF {

	public static void main(String[] args) {
		
//false	// if (condition)  -true
//		{
//			//code  => program stop
//		}
//false		else if(condition) //true
//		{
//			//code => program stop
//		}
//false		else if(condition) //true
//		{
//			//code  proram stop
//		}
//		else
//		{
//			//code
//		}
		
		Scanner sc=new  Scanner(System.in);
		
		System.out.println("Enter Price of Product..");
		
		double price=sc.nextDouble();
		
		
		
		if(price >= 5000)
		{
			System.out.println("20% discount");
			 
			double discount= price * 0.20;
			
			double finalPay=price-discount;
			
			System.out.println("After discont need to Pay Rs : "+finalPay);
		}
		else if(price<5000 && price>=3000)
		{
			System.out.println("15% discount");
            double discount= price * 0.15;
			
			double finalPay=price-discount;
			
			System.out.println("After discont need to Pay Rs : "+finalPay);
		}
		else if(price<3000 && price>=1000)
		{
			System.out.println("10% discount");
            double discount= price * 0.10;
			
			double finalPay=price-discount;
			
			System.out.println("After discont need to Pay Rs : "+finalPay);
		}
		else
		{
			System.out.println("No discount");
		}
			
				
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
