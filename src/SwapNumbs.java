//Write a Java Program to swap two numbers using and without using the third variable.
public class SwapNumbs {

	public static void main(String[] args) {
		
		int num1=9;
		int num2=10;
		int num3=0;
		
		System.out.println("Original values before swapping for " + "num1 = " + num1 +  " num2 = " + num2);
		usingThird(num1,num2,num3);
		System.out.println("Original values before swapping for " + "num1 = " + num1 +  " num2 = " + num2);
		withoutThird(num1,num2);
		
		

	}

	//using the third variable.
	public static void usingThird(int num1,int num2,int num3)
	{
		
		num3=num1;
		num1=num2;
		num2=num3;
		System.out.println("After swapping the values for " + "num1 = " + num1 +  " num2 = " + num2);
	}
	//without using the third variable.
	public static void withoutThird(int num1,int num2)
	{
		num1=num1+num2;  //9+10=19
		num2=num1-num2;  //19-10=9
		num1=num1-num2;  //19-9=10
		
		System.out.println("After swapping the values for " + "num1 = " + num1 +  " num2 = " + num2);
		
	}
	
}
