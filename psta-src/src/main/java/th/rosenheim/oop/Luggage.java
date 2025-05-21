package th.rosenheim.oop;

//In this class we create the luggage.
public class Luggage {

    private String name;
    private int weight;

    //name of the luggage and weight in gramm
    public Luggage(String name, int weight){
        this.name = name;
        this.weight = weight;
    }

    //We need the weight for the sort algorithm in the Tour class.
    public int getWeight(){
        return weight;
    }

    //We need the name for Participants.toString, to show the values of the backpack.
    public String getName(){
        return name;
    }

    //We need the name and weight for the Participants.toString method.
    @Override
    public String toString(){
        return "- " + name + " (" + weight + " gramm)  \n";
    }
}
