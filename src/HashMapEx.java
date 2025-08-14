//Write a program creates a HashMap to store name and phone number (Telephone book). 
//When name is give, we can get back the corresponding phone number. simultaneously

import java.util.HashMap;

public class HashMapEx {

	public static void main(String[] args) {
		
		HashMap<String,String> phbook = new HashMap<String,String>();
		hashDetails(phbook,"Vasant","7788998877");
		hashDetails(phbook,"Sushant",null);
		hashDetails(phbook,"Harry","8899445533");
		hashDetails(phbook,"Oggy","5511223344");
		hashDetails(phbook,"Jeevan","9900998877");
		

	}
	public static void hashDetails(HashMap<String,String> phonebook, String name,String phno)
	{
		
		
		phonebook.put(name, phno);
		//System.out.println("Name "+name+ " Telephone number" + phno);
		
		if(phno!=null)
		{
			System.out.println("Phone number for " + name + " is " +phno);
		}
		else
			System.out.println("Phone number is not available for " +name);
		
	}

}
