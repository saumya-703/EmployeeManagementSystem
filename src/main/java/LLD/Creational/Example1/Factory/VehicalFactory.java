package LLD.Creational.Example1.Factory;

public class VehicalFactory{
    public Vehical createVehical(String type){
        if(type.equals("car")){
            Vehical v= new car();
            return v;
        }
        else if(type.equals("bus")){
            Vehical v= new bus();
            return v;
        }
            Vehical v= new truck();
        return v;
    }
}
