package imp.programms;

import java.util.Scanner;

public class PrimeNumbs {

	//Algorithm:
    //Take num n to check if the given numb is prime
    //Iterate through a for loop and start the iteration with 2 since 0 and and 1 are NOT primes
    //Check if the i value is less than n/2 because all the end values are divisible by 2
    //Inside forloop check a if condition to check if thegiven number is diviible by 2 and the reminder is 0 then its NOT a prime
    //Else If the given number is NOT divisible by 2 then its a prime number
	
	static boolean method1(int n) {
		
		
		for(int i = 2;i<=n/2;i++){
            
            if(n%i==0){
                
              return false;  
                
            }
        }
        return true;
	}
	
	//Algorithm:
	//Logic:Iterate through a for loop and start the iteration with 2 since 0 and and 1 are NOT primes
	//Check if the value of i should be less then square root of n.(Read this from small egypt note book)
	//We can user Math.sqrt class also to check.
	//If the interviewer do not want inbuild functionality then use i*i=n
	
	
	static boolean method2(int n){
		
		for(int i = 2;i*i<=n;i++){
            
            if(n%i==0){
                
              return false;  
                
            }
        }
        return true;
	}
	
	
	static boolean method3(int n){
		
		if(n == 1) {
			
			return false;
		
        }
		if(n==2 || n==3) {
			
			
			return true;
			
		}
		if(n%2==0 || n%3==0) {
			
			return false;
		}
		for(int i=5;i*i<=n;i=i+6) {
			
			if(n%i==0 || n%(i+2)==0) {
				
				return false;
			}
			
			
		}
        return true;
	}
	
	 
	public static void main(String[] args) {
		
		
		    Scanner scan = new Scanner(System.in);
	        System.out.println("Enter value to check if its prime");
	        int n = scan.nextInt();
	        
	        //System.out.println("Given number is prime or not  = " + method1(n));
	        
	        System.out.println("Given number is prime or not  = " + method2(n));

	}

}



