//Write a program to convert given a given decimal number into Binary number.

import java.util.Scanner;

public class DectoBinary {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a decimal number to convert = ");
		int dec = sc.nextInt();
		String bin = binarycheck(dec);
		System.out.println("Binary number is = " +bin);	
		
	}
	
	
	public static String binarycheck(int decimal)
	{
		if(decimal==0)
		{
			return "0";
			
		}
		StringBuffer buff = new StringBuffer();
		while(decimal>0)
		{
			
			int remainder =0;
			remainder = decimal%2;
			buff.insert(0, remainder);
			decimal = decimal/2;
			
		}
		return buff.toString();
			
		
		
	}

}
