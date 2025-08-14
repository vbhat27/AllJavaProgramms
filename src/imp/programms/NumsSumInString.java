package imp.programms;

public class NumsSumInString {

	static int digitsFind(String str){
        
        int sum  =0 ;
        String str1 = "";
        
        
      //  char[] ch = str.toCharArray();
        
        for(int i = 0;i < str.length();i++){
            
        	
        	
            if(Character.isDigit(str.charAt(i))){
               
            	sum = sum + Character.getNumericValue(str.charAt(i));
                
            }
            
        }
        
      
        return sum;
        
    }
	
	public static void main(String[] args) {
		
		String str  = "ABCD12";
        
        int sum = digitsFind(str);
        
        System.out.println(sum);

	}

}
