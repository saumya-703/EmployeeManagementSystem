package LLD.OOPs;

public class Driver {
    public static void main(String[] args) {
        Animal animal1= new Dog();
        Animal animal2= new Cat();
        Animal animal3= new Animal();
        animal3.sound();
        animal1.sound();
        animal2.sound();
    }
}
