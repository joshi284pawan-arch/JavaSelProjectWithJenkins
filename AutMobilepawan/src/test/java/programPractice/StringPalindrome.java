package programPractice;

public class StringPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 String tree = "KayaK";
 //String lower = tree.toLowerCase();
 
 String newvalue = " ";
 boolean flag = true;
 
 for (int i=tree.length()-1;i>=0;i--)
 {
	 newvalue = newvalue + tree.charAt(i);
	 
	 System.out.println("new value is"+ " "+newvalue);
	 
	 	
 }
 
 System.out.println("new outside  is"+ " "+newvalue);
 if (flag)
 {
	 System.out.println("It is palindrome");
 }
 else
 {
	 System.out.println("waste");
 }
	}

}
