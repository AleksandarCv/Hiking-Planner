package th.rosenheim.oop;

//This is the class where we create the tourguide.
public class Tourguide extends Person {

    //Uses the constructor of the super class (Person).
    public Tourguide(String name){
        super(name);
    }

    //We need the name for Tour.toString.
    @Override
    public String getName() {
        return super.getName();
    }
}
