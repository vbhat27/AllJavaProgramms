/*The background of the question lies in the roman empire where they were a very dominating & strong empire. 

The Roman army used to kill in a very strategic way. They used to make people stand in a circle and asked them to kill each other until one person is remaining in a way that every third person dies.

Once a Jewish mathematician Josephus also caught by the Romans along with other Jewish army people. 

Being a smart mathematician, Josephus devised a way to actually find the position of the person who will remain alive after the death game. */

package imp.programms;

import java.util.Scanner;

public class JosephusProblem {

	static int josephs(int n, int k) {
		
		while(n==1) {
			
			return 0;
		}
		
		return (josephs(n-1,k)+k)%n;
		
	}
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int k = scan.nextInt();
		
		
		System.out.println(josephs(n,  k));
		
	}

}
