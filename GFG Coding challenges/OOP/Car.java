package OOP;

class Demo {
   
    String brand;
    String model;
    int year;
    
    public Demo(String b, String m, int y) {
    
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
