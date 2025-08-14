
public class CharReplacement {

	public static void main(String[] args) {
		
		
		
		   String str  = "Veena Bhat";
	       String[] str1 =str.split(" ");
	       String trimmed = str1[0].trim();
	       
	       System.out.println("Required name " + trimmed);
	         
	       StringBuilder sb = new StringBuilder();
	       
	       for(int i=0;i<trimmed.length();i++){
	           
	           char c = str.charAt(i);
	           if(c=='a'){
	               
	               sb.append('e');
	               
	           }else if(c=='e'){
	               
	                sb.append('a');
	               
	           }
	           else{
	               
	               sb.append(c);
	           }
	           
	       }
	      
	      String newStr = sb.toString();
	       System.out.println("Modified name " + newStr);

	}

}
