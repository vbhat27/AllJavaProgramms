//Write a Java Program to iterate ArrayList using for-loop, while-loop, and advance for-loop.

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class ArrayListExample {

	public static void main(String[] args) {
		
		ArrayList<Integer> arrays = new ArrayList<>();
		
		arrays.add(19);
		arrays.add(20);
		arrays.add(21);
		arrays.add(22);
		arrays.add(23);
		
		System.out.println(arrays);
		System.out.print("**********************************************");
		System.out.println();
		
		//While loop
		Iterator it = arrays.iterator();
		
		while(it.hasNext()) {
			
			System.out.println(it.next());
		}
		System.out.print("**********************************************");
		System.out.println();
		//Advanced for loop
		for(Integer arr:arrays) {
			
			System.out.println(arr);
			
		}
		System.out.print("**********************************************");
		System.out.println();
		//Normal for loop
		for(int i=0;i<arrays.size();i++) {
			
			System.out.println(arrays.get(i));
		}
		
		
	}

}
