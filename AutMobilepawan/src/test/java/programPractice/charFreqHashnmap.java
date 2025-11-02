package programPractice;

import java.util.HashMap;

public class charFreqHashnmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str ="hello world";
		
		HashMap<Character,Integer> hs = new HashMap<Character,Integer>();
		
		for (char ch: str.toCharArray())
		{
			if (ch!=' ')
			hs.put(ch,hs.getOrDefault(ch, 0)+1);
		}
		
		System.out.println("Value is"+ " "+hs);
		
	}}
