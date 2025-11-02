package PawanAppium.AutMobilepawan;

import java.util.ArrayList;

public class Collectiontry {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "AAABBCCC";
		
		ArrayList<String > a = new ArrayList<String>();
		
		
		//a.add(str.charAt(0), 'A');
		//a.add("A");
		a.add(0, "A");
		a.add(1, "A");
		a.add(2, "A");
		a.add(3, "B");
		a.add(4, "B");
		a.add(5, "C");
		a.add(6, "C");
		a.add(7, "C");
		
		for(String value: a)
		{
			System.out.println("Values are " + value);
			System.out.println("Size is "+a.size());
		}
		
		
		

	}

}
