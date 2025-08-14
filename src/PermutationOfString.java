import java.util.Scanner;

public class PermutationOfString {
	
	
	static void permutations(char[] ar,int fi ) {
		
		
		if(fi==ar.length-1)		{
			 
			System.out.println(ar);
			return;
		}
		
		for(int i=fi;i<ar.length;i++) {     //fi = 0 
			
			
			swap(ar,i,fi);					//0,0,0
			permutations(ar,fi+1);			//0,1
			swap(ar,i,fi);
			
			
		}
		
		
		
		
	}
	
	static void swap(char[] ar,int i,int fi) {
		
		char temp = ar[i];
		ar[i] = ar[fi];
		ar[fi] = temp;
		
		
	}
	

	public static void main(String[] args) {
		
	       Scanner sc = new Scanner(System.in);
	       String str = sc.next();
	       permutations(str.toCharArray(),0);
		
		
		
	    }

}
