package demo;

import java.util.Arrays;

public class LearnArray {

	public static void main(String[] args) {

		//Declaring array - one format
		
		int[] a = new int[5];
		a[0] = 10;
		a[1] = 20;
		a[2] = 30;
		a[3] = 40;
		a[4] = 50;
		
		System.out.println("First Array length: "+a.length); // Gives the length (size) of the array -> output is 5
		
		System.out.println(a); //Gives output as --> [I@15db9742 - We can't understand it
		
		System.out.println(Arrays.toString(a)); //Gives output as --> [10, 20, 30, 40, 50]. Understandable
		
		/*System.out.println(a[5]); 
		 * Array length is 5. But index will be from 0 to 4. So calling this a[5] will give "ArrayIndexOutOfBoundsExecption" - at runtime
	     
	     *System.out.println(a[-1]);
	     *Calling with negative index also gives 'ArrayIndexOutOfBoundsExecption'
	     */
		
		
		//Declaring array - another format
		
		String fruits[] = {"Apple", "Banana", "Orange", "Kiwi", "Avacado", "Blueberry", "Guava"};
		
		System.out.println("Second Array length: "+fruits.length);
		
		//for loop 
		for(int i=0;i<fruits.length;i++)
		{
			System.out.println(fruits[i]);
		}
		
		System.out.println();
		
		System.out.println("Second Array values: "+Arrays.toString(fruits));
		
		System.out.println();
		
		//for each loop
		for(String fruit : fruits)
		{
			System.out.println(fruit);
		}
		
		System.out.println(fruits); // output is [Ljava.lang.String;@6d06d69c - We can't understand
		
	}

}
