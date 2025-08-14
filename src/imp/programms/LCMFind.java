//Java program to find the LCM(Least Common Multiple) 
//BLCM is both the nums should be divisible by same num and the reminder should be zero

package imp.programms;

import java.util.Scanner;

public class LCMFind {

static int bruteForceWay(int a ,int b){
        
        //This variable is to store the result
        //Using inbuilt class Math finding the maximum element
        int res = Math.max(a,b);
        while(true){
            
            //This condition checks if both the numbs are divisible by same num or not
            if(res%a==0 && res%b==0){
                
                //If the condition satisfies then break out of the loop
                break;
                
            }
            //Incrementing the res value by 1
            res++;
        }
        //Return the res value
        return res; 
       
    }
static int gabrieleWay(int a ,int b){
	
	 
	return a*b/dcdGabrielLameWay(a,b);
	
	
}
    

static int dcdGabrielLameWay(int a, int b) {
	
	while(a!=0 && b!=0) {
		
		if(a>b) {
			
			
			a=a%b;
			
		}
		else if(b>a) {
			
			b=b%a;
		}
		
	}
	if(a!=0) {
	return a;
	}
	else{
		return b;
	}

}
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter value for a");
        int a = scan.nextInt();
         System.out.println("Enter value for b");
        int b = scan.nextInt();
        
        //System.out.println("LCM of a and b value is  = " + bruteForceWay(a,b));
    
        
        System.out.println("GCD of a and b value is  = " + gabrieleWay(a , b));
    }
	
}
