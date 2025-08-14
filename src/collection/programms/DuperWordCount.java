package collection.programms;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class DuperWordCount {

	
	static void findDuplicate(String inputString) {
		
		
		String words[] = inputString.split(" ");
		
		Map<String,Integer> wordCount = new HashMap<String,Integer>();
		
		for(String word:words) {
			
			if(wordCount.containsKey(word)) {
				
				wordCount.put(word.toLowerCase(), wordCount.get(word)+1);
				
			}
			else {
				wordCount.put(word, 1);
			}
			
			
		}
		
		System.out.println(wordCount.keySet());
		
		
		Set<String> wordsInString = wordCount.keySet();
		
		for(String word : wordsInString) {
			
			if(wordCount.get(word)>1) {
				
				System.out.println(word + ":" + wordCount.get(word));
			}
			
		}
		
		
	}
	
	public static void main(String[] args) {


		String inputString = ("Hey Java is Java best language is Java");
		
		
		findDuplicate(inputString);

	}

}
