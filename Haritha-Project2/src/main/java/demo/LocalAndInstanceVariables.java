package demo;

public class LocalAndInstanceVariables {
	
	int a;   //instance variable. No need to initialize manually since it will have default value
	
	void test()
	{
		System.out.println("This is a Global method");
	}
	
	void addData(int b, int c)
	{
		int a = 15; //Local Variable. Must be initialized.
		System.out.println(a);       //Here 'a' will be local variable with value 15.
		System.out.println(this.a);  //Here 'a' will be global/instance variable with value 0. 
		                             //"this" keyword is used to refer global variables & methods
		
		System.out.println("Sum with Local Variable: "+(a+b+c));
		System.out.println("Sum with Global/Instance Variable: "+(this.a+b+c));
		
		this.test();  //this keyword is used to refer global method here
	}

	public static void main(String[] args) {
		
		LocalAndInstanceVariables object = new LocalAndInstanceVariables();
		object.addData(5, 10);		
	}

}
