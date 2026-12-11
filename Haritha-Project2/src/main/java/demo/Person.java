package demo;

//Static Method Learning

public class Person {
	
	public void eat()
	{
		System.out.println("This is 'Non Static' method");
	}
	
	public static void sleep()
	{
		System.out.println("This is 'Static' method");
	}
	
	public static void main(String[] args) {
		
		Person p = new Person();
		p.eat();
		
		sleep();
		//Person.sleep(); 
		
		//class name is required if we execute the static method from another class. 
        //But for executing inside same class only specifying static method name is sufficient

		//An Existing Static method -> in Integer Class - parseInt() method
		String a = "10";
		String b = "20";
		
		System.out.println("String Concat: "+(a+b));
		
		int c = Integer.parseInt(a);
		int d = Integer.parseInt(b);
		
		System.out.println("Sum: "+(c+d));

	}

}
