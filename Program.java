import java.util.ArrayList;

public class Program {
    public static void main(String[] args) {

        ArrayList<Vehicle> list = new ArrayList<Vehicle>();

        Vehicle v1 = new Vehicle("Banana boat", 2019);
        Vehicle c1 = new Car("toyota", 2020);
        Vehicle m1 = new Motorcycle("Yamaha", 2022);
        Vehicle b1 = new Bicycle("Trinx", 2024);

        list.add(v1);
        list.add(c1);
        list.add(m1);
        list.add(b1);

        Vehicle.printVehicleInfo(m1);

        // v1.start();
        // c1.start();
        // m1.start();



        // for(int i = 0; i < list.size() ; i ++)
        // {
        //     list.get(i).start();
        // }


        



    }
}
