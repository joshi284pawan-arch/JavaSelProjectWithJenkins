package programPractice;

import java.util.HashMap;

public class countCharactersnvalueinString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  
		String str = "Highlights";
		
		String you = str.toLowerCase();
		 
		char string[] = you.toCharArray();
		
		HashMap<Character,Integer> hs = new HashMap<Character,Integer>();
		
		for (char c: string)
		{
			if (hs.containsKey(c))
			{
				// if character repeated increase it by 1
				hs.put(c, hs.get(c)+1); // rememver this line well
				// get m/d is used to get the value associated with a given key
			}
			else
			{
				// else keep the character value as 1 only
				hs.put(c, 1);
			}
		}
		
		System.out.println("value of char is" + " "+hs);
	}

}
