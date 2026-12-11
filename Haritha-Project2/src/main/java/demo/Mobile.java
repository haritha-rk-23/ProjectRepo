package demo;

public class Mobile {
	
	//Function overloading (or) Method overloading
	
	//Same method name with different type of arguments (or) different number of arguments
	
	public void receiveCall(int num)
	{
		System.out.println("Received call from Integer: "+num);
	}
	
	private void receiveCall(String number)
	{
		System.out.println("Received call from String: "+number);
	}
	
	protected void receiveCall(int phoneNumber, int countryCode)
	{
		System.out.println("Received call from No: "+phoneNumber+", CountryCode: "+countryCode);
	}
	
	void playGame()
	{
		System.out.println("Playing Game");
	}
	
	//Defined the access modifiers public, private, protected and default (package) above

	//Creating main method in this same class itself below
	
	public static void main(String[] args) {
		
		//Creating object for the class - To call the methods and variables
		
		Mobile mobile = new Mobile();
		
		//Calling the methods with appropriate parameters/arguments
		
		mobile.receiveCall(12345);              // int
		mobile.receiveCall("ONE678910");        //STring
		mobile.receiveCall(45678, 91);          // int, int
		
		mobile.playGame();
		
	}

}
