package OOP;

class Demo {
    // Define the properties brand, model and year
    String brand;
    String model;
    int year;
     

    // Constructor
    public Demo(String b, String m, int y) {
        // Initialize brand, model, and year
        brand=b;
        model=m;
        year=y;
    }

   
    public void displayDetails() {
      
        System.out.println("Car Details:");
        System.out.println("Brand: "+brand);
        System.out.println("Model: "+model);
        System.out.println("Year: "+year);
    }
}

class Car {
    public void fun(String brand, String model, int year) {
        
       
        Demo car = new Demo(brand, model, year);
        car.displayDetails();
    }
}