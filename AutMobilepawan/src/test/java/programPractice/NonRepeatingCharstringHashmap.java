package programPractice;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class NonRepeatingCharstringHashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 String str = "aaabbccceddd";
 
 LinkedHashMap <Character,Integer> hs = new LinkedHashMap<Character,Integer>();
 
 for (char ch: str.toCharArray())
 {
	 hs.put(ch, hs.getOrDefault(ch, 0)+1);
 }
 System.out.println("values "+" "+hs);
		 
 for (char ch: hs.keySet())
 {
	 if (hs.get(ch)==1)
	 {
		System.out.println("new is"+" "+ch); 
		break;
		
	 }
 }
 
	}

}
