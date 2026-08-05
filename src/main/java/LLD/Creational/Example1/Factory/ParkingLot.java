package LLD.Creational.Example1.Factory;

public class ParkingLot {
    public static void main(String[] args) {
        String type= "car";
        VehicalFactory cf= new VehicalFactory();
        Vehical v = cf.createVehical(type);
        System.out.println(v.accelerate());
        v.stop();
        v.statTime();
    }
}
