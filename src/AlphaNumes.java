import java.security.SecureRandom;
import java.util.UUID;

public class AlphaNumes {

	public static void main(String[] args) {
		
		
		
		//Method 1: Using UUID class
		String reqString = UUID.randomUUID().toString();
		reqString= reqString.replace("-", "");
		reqString = reqString.substring(0, 6);
		
		System.out.println(reqString);
		
		
		//Method 2: Using SecureRandom Class
		
		int limit = 6;
		String alphabet = "ddfdjkj232bbj1212kkn";
		String reqStrings = "";
		
		SecureRandom random = new SecureRandom();
		
		for(int i=0;i<limit;i++) {
			
			int index = random.nextInt(alphabet.length());
			reqStrings = reqStrings+alphabet.charAt(index);
			
		
			
			
		}
		System.out.println(reqStrings);

}
}