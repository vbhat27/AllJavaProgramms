
public class JunkAndAlpaNumes {

	public static void main(String[] args) {
		
		//Method 1: Using for loop
		
		   String str = "v*e^*en!@a GGGG987&&*& KJ(*GH";
	       String newStr = "";
	       String alphChar ="";
	       
	       for(int i=0;i<str.length();i++){
	           
	           if(Character.isAlphabetic(str.charAt(i)) || Character.isDigit(str.charAt(i)))
	            {
	                newStr=newStr+str.charAt(i);
	               
	            }  
	            else{
	                
	                alphChar=alphChar+str.charAt(i);
	                
	            }
	       }
	       System.out.println("Only alphabetic characters = " +  newStr);
	       System.out.println("Only special characters = " +  alphChar);

	        
		//Method 2: Using built in class replace
	        

			   String str1 = "v*e^*en!@a GGGBG9H87a&&T*& KJ(*GH";
		      
		       
		       //Here this is regular expression [^a-zA-z0-9]
		       //^ symbol represents NOT/exclude
			   str1 =str1.replaceAll("[^a-zA-Z0-9]", "");
		       
		       System.out.println("Only Alpha Numes = " + str1);
	        
	}

}
