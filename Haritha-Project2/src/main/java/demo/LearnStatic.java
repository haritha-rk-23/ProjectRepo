package demo;

// Static variable Learning

public class LearnStatic {
	
	int x = 0;         //Non Static variable belongs to Object & gets initialized during every object creation
	static int y = 0;  //Static variable belongs to Class & it will get initialized only once.
	
	void increment()
	{
		x++;
		y++;
		System.out.println("Static Variable: "+x+ " ------ Non Static Variable: "+y);
	}
	
	public static void main(String[] args) {
		
		System.out.println("Creating First Object");
		LearnStatic ls = new LearnStatic();
		ls.increment();
		ls.increment();
		
		System.out.println("Creating Second Object");
		LearnStatic ls2 = new LearnStatic();
		ls2.increment();
		ls2.increment();
		
		System.out.println("Creating Third Object");
		LearnStatic ls3 = new LearnStatic();
		ls3.increment();
		ls3.increment();
		ls3.increment();
		
		
		//Executing a static method written in another class. So ClassName.methodName is specified
		System.out.println("=================");
		Person.sleep(); 
	}

}
