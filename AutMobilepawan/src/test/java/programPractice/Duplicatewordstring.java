package programPractice;

public class Duplicatewordstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String string = "Big black bug bit a big black dog on his big black nose";
		
		String lower = string.toLowerCase();
		
		String[] words = lower.split(" "); // here remember split returns an array of string so split makes string to array here
		int count;
		System.out.println("duplicate words are");
		
		for (int i=0;i< words.length;i++)
		{
			 count =1;
			for (int j=i+1;j<words.length;j++)
			{
				if (words[i].equals(words[j] ))
				{
					count ++;
					words[j]="0";
				}
			}
			if (count > 1  && words[i]!="0")
			{
				System.out.println(words[i]);
			}
		}
		
		
	}

}
