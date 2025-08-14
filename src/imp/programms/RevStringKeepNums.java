//Reverse a string without affecting special characters or Spaces
package imp.programms;

public class RevStringKeepNums {

	public static void main(String[] args) {
		
		  String test = "vee$12na*^&Bh^&^a90";
	        
	        char[] ch = test.toCharArray();
	       
	        int l = 0;
	        int r = ch.length-1;
	        
	        while(l<r){
	            
	            if(!Character.isAlphabetic(ch[l])){
	                
	                l++;
	            }
	            
	            else if (!Character.isAlphabetic(ch[r])){
	                
	                r--;
	            }
	            else{
	                  
	                char temp = ch[r];
	                ch[r] = ch[l];
	                ch[l] = temp;
	                l++;
	                r--;
	            }
	        }
	        
	        String str = new String(ch);
	        
	        System.out.println(str);

	}

}
