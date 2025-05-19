package th.rosenheim.oop;

//This is the super class of Participants and Tourguide
public abstract class Person {

    private String name;

    public Person(String name){
        this.name = name;
    }

    //We need this method for the Participants and Tourguide .toString.
    public String getName(){
        return name;
    }
}
