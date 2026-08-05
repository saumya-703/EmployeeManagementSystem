package LLD.Creational.Example1.Factory;

public class bus implements Vehical{

    @Override
    public void statTime() {
        System.out.println("11:00");
    }

    @Override
    public void stop() {
        System.out.println("12:00");
    }

    @Override
    public int accelerate() {
        return 120;
    }
}
