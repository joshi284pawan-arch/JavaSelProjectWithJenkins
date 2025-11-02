
public class ToFindMissingNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		 int[] numbers = {1, 2, 3, 4, 5, 7, 8, 9, 10, 11};

	        int n = numbers.length + 1; // Total numbers should be 11 (1 to 11)
	        int expectedSum = n * (n + 1) / 2; // Formula for sum of first n natural numbers

	        int actualSum = 0;
	        for (int num : numbers) {
	            actualSum += num;
	        }

	        int missingNumber = expectedSum - actualSum;

	        System.out.println("The missing number is: " + missingNumber);
	    }
	
}
