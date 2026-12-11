package demo;

public class MyCar {

	public static void main(String[] args) {

		Car object = new Car(); //object created
		
		String carBrand = object.brand; //variables called and value assigned to local variable
		int carModel = object.model;
		
		System.out.println("Brand: "+carBrand+", Model: "+carModel);
		
		boolean isPetrol = object.fuelPetrol(); //methods called and value assigned to local variable
		if(isPetrol == true)
			System.out.println("Fuel is Petrol");
		
		String carType = object.typeOfCar();
		System.out.println("Car Type: "+carType);
		
		int value = object.test();
		System.out.println("Test: "+value);
		
	}

}
