import java.util.Arrays;

public class ArraySort {

	public void test()
	 {
	    int[] numbers = {10,45,23,90,1};
	    Arrays.sort(numbers);
	    System.out.println("Lowest number in the given Array = " + numbers[0]);
	    System.out.println("Lowest number in the given Array = " + numbers[4]);
	    System.out.println("Reverse order of given Array = " );
	    int count =0;
	    for(int i=(numbers.length)-1;i>=0;i--)
	    {
	        System.out.println(numbers[i]);
	        count++;
	    }
	    System.out.println("Total count of arrays= " + count);
	}
	public static void main(String[] args) {
		ArraySort exc = new ArraySort();
		    exc.test();

	}

}
