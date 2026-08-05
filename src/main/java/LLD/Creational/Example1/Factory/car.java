package LLD.Creational.Example1.Factory;

public class car implements Vehical{
    @Override
    public void statTime() {
        System.out.println("10:00");
    }

    @Override
    public void stop() {
        System.out.println("11:00");
    }

    @Override
    public int accelerate() {
        return 90;
    }
}
