
public class EvenandOddinArray {

	public static void main(String[] args) {

		int[] nums = { 3, 1, 6, 4, 9, 2, 10 };
		int even = 0;
		int odd =0;

		for (int i = 0; i < nums.length; i++) {

			
				if (nums[i] % 2 == 0) {

					even++;
					
					

				} 
				
				else  {
					odd++;
					
				}
				
			
		}

		System.out.println("Even numbers are : " +even);
		System.out.println("Odd numbers are : " +odd);

	}

}
