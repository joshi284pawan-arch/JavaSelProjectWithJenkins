package programPractice;

public class Duplicatecharstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	    String string1 = "Great responsibility";    
	    
	    int count; 
	    
	    char[] str = string1.toCharArray();
	    int i;
	    System.out.println("Duplicate characters are");
	    
	    for ( i=0;i< string1.length();i++)
	    {
	    	count =1;
	    	
	    	for ( int j=i+1;j<string1.length();j++)
	    	{
	    		if (str[i]== str[j] && str[i]!=' ')
	    		{
	    			count++;
	    		str[j]= '0';
	    		}
	    	}
	    	
	    if(count >1 && str[i]!='0') // remember this conditn sud be written outside 2nd for loop
    	 
 	    System.out.println(str[i]);
	   
}
}
}