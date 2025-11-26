public class Motorcycle extends Vehicle {
    Motorcycle(String name, int year){
        super(name, year);
    }

    public void start(){
        System.out.println("Motorcycle started.");
    }
}
