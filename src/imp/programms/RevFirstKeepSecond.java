package imp.programms;

public class RevFirstKeepSecond {

	 static void reverse(String str){
		    
	        
	        String[] newStr = str.split(" ");
	        String first = newStr[0];
	        String second = newStr[1];
	        
	        String rev = " ";
	        for(int i=first.length()-1;i>=0;i--){
	            
	                
	                rev =  rev + first.charAt(i) ;
	        
	            
	            
	        }
	        System.out.println(rev+ " " + second);
	        
	        
	    }
	
	public static void main(String[] args) {
		
		 String str = "Veena Bhat";
	        
	        reverse(str);
	        
	}

}
