package programPractice;

public class Dividestringequal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str ="aaaabbbbcccc";
		
		 int len = str.length();
		 
		 int n=3; int temp =0;
		 int chars = len/n;
		  
		 String []newstr = new String [n];
		 
		 if(len % n !=0)
		 {
			 System.out.println("String cannot be divided");
		 }
		 
		 for (int i=0;i< len;i = i+chars)
		 {
			 String part = str.substring(i,i+chars);
			newstr[temp]= part;
			temp++;
			 
		 }
		 System.out.println(n +"equal parts are");
		 
		 for (int i=0; i<newstr.length;i++) // here we are printing arrays
		 {
			 System.out.println("values are"+ " "+ newstr[i]);
		 }
	}

}
