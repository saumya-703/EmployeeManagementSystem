package LLD.Creational.Example1.Factory;

public class truck implements Vehical {
    @Override
    public void statTime() {
        System.out.println("2:00");
    }

    @Override
    public void stop() {
        System.out.println("3:00");
    }

    @Override
    public int accelerate() {
        return 150;
    }
}
