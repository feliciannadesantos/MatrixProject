
public class MatrixRunner
	{
public static void main(String[] args)
	{
		double counter = 0; 
		int sum = 0;
		int maxNumber = Matrix.myArray[0][0];
		int minNumber = Matrix.myArray[0][0];
		for (int row = 0; row < Matrix.myArray.length;row++)
			{
				if (maxNumber > Matrix.myArray[0][0])
					{
						
					}
				for (int col = 0; col < Matrix.myArray[0].length;col++)
					{
					counter++;
					sum = sum + Matrix.myArray[row][col];
					}
				
			}
		double quotient = sum/counter;
		System.out.println(counter);
		System.out.println("The average of all the numbers in the array is " + quotient);
	}
	}
