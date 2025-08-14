//Write a program to print below pattern:(n=4)
//                  *
//                *   *
//             *   *    *
//           *   *    *   *
public class Pattern1 {

	public static void main(String[] args) {
		
		Pattern1 pat = new Pattern1();
		pat.printpattern(5);

	}
	
	public void printpattern(int num)
	{
		
		for(int i=0;i<num;i++)
		{
			
			System.out.println("   ");
			for(int j=i+1;j<i;j++)
			{
				System.out.println("*   ");
				
			}
		}
		
	
		
		
	}

}
