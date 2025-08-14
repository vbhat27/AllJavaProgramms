//Write a program to find second largest number in an integer array?
public class Practice {
	
	
static void swapNum(int num1, int num2) {
	

	System.out.println("Before swap num1 = " + num1 + "num 2 = " + num2);

	
		num1 = num1 + num2;   //47
		num2 = num1 - num2;			  //47-22 = 25
		num1 = num1 - num2;
		
		
		System.out.println("After swap num1 = " + num1 + "num2 = " + num2);
	
}
	
public static void main(String[] args) {

	
	int num1 = 22;
	int num2 = 25;
	
	swapNum(num1,num2);
	
}
}
