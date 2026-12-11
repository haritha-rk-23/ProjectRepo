package demo;

public class LearnConstructor {

	String name;   //These are instance variables also known as Global variables
	Byte age;
	float weight;
	double height;
	long mobileNumber;
	int id;
	short salary;
	char initial;
	boolean isReady;
	
	// Default Constructor without parameters
	/*
	public LearnConstructor()
	{
		System.out.println("This is default constructor");
	} 
	*/
	
	//Parameterized Constructor
	public LearnConstructor(String name,Byte age,float weight,double height,long mobileNumber,int id,short salary,char initial,boolean isReady)
	{
		System.out.println("This is parameterized constructor");
		
		this.name = name;   //These are local variables also known as Global variables
		this.age = age;
		this.weight = weight;
		this.height = height;
		this.mobileNumber = mobileNumber;
		this.id = id;
		this.salary = salary;
		this.initial = initial;
		this.isReady = isReady;
	}
	
	void displayValues()
	{
		System.out.println("Name: "+name+"\nAge: "+age+"\nWeight: "+weight+"\nHeight: "+height+
		          "\nMobile: "+mobileNumber+"\nID: "+id+"\nSalary: "+salary+"\nInitial: "+initial+"\nIsReady: "+isReady);
	}
	
	public static void main(String[] args) {
		
		//LearnConstructor obj = new LearnConstructor();
		LearnConstructor obj = new LearnConstructor("Haritha", (byte) 30, 50.55f, 160.5656, 67895678l, 234567, (short) 1000, 'K', true);
		obj.displayValues();
        
	}

}
//For Byte and Short type casting reuired while passing the values for params
