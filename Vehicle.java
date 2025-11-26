public class Vehicle{
    private String name;
    private int year;
    

    public Vehicle(String name, int year) {
        this.name = name;
        this.year = year;
    }

    public void start(){
        System.out.println("Vehicle started.");
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }

    public static void printVehicleInfo(Vehicle vehicle){
        System.out.println("Name: "+ vehicle.name + ", year: "+ vehicle.year);
    }
    
}