package programPractice;

public class freqChar {

	public static void main(String[] args) {
 String str = "Responsibility";
 
 int[] freq = new int[str.length()];
 int i,j;
 
 char []string = str.toCharArray();
 
 for (i=0;i<str.length();i++)
	 
 {
	 freq[i]=1;
	 for (j=i+1;j<str.length();j++)
	 {
		 if (string[i]==string[j] )
		 {
			 freq[i]++;
			 string [j]='0';
		 }
		 
	 }
 }
	 System.out.println("String and frequencies are");
	 
	 for (i=0;i<freq.length;i++)
	 {
		 if (string[i]!=' ' && string[i]!='0')
		 System.out.println(string[i] + "- "+ freq[i]);
	 }
	 
 }
	}

