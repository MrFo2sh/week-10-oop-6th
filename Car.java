public class Car extends Vehicle {
    Car(String name, int year){
        super(name, year);
    }

    public void start(){
        System.out.println("Car started.");
    }
}
