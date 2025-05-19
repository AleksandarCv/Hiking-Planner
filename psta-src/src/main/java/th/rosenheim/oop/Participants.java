package th.rosenheim.oop;

import java.util.ArrayList;

public class Participants extends Person {

    private int age;
    private ArrayList<Luggage> backpack;

    //For the tourparticipants we need the name, the age, and create a
    public Participants(String name, int age){
        super(name);
        this.age = age;
        this.backpack = new ArrayList<>();
    }

    //We have to sort the participants by age for the Tour.sortLuggage() method.
    //BEGRÜNDUNG
    public int getAge(){
        return age;
    }

    //KOMMENTAR fehlt
    public ArrayList<Luggage> getLuggage(){
        return backpack;
    }

    //KOMMENTAR FEHLT
    public void clearLuggage(){
        backpack.clear();
    }

    //KOMMENTAR FEHLT
    public void addBackpack(Luggage l){
        backpack.add(l);
    }

    //This string returns the participant and the values of backpack (luggage)
    @Override
    public String toString(){

        StringBuilder sb = new StringBuilder();

        sb.append("Participant: " + super.getName() + "\n");
        sb.append("Backpack: " + "\n");

        //We have to ensure, that the last luggage of the backpack prints a ".".
        for(int i = 0; i < backpack.size(); i++){
            if(i < backpack.size()-1){
                sb.append(backpack.get(i).getName() + " (" + backpack.get(i).getWeight() + " gramm), ");
            } else {
                sb.append(backpack.get(i).getName() + " (" + backpack.get(i).getWeight() + " gramm). ");
            }
        }
        return sb.toString();
    }
}
