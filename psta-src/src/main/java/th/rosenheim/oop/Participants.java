package th.rosenheim.oop;

import java.util.ArrayList;

//In this class we create the participants and manage their backpack.
public class Participants extends Person {

    private int age;
    private int backpackWeightGramm = 0;
    private ArrayList<Luggage> backpack;

    //For the tour participants we need the name, the age, and create a "backpack".
    public Participants(String name, int age){
        super(name);
        this.age = age;
        this.backpack = new ArrayList<>();
    }

    //We add here the luggage to the backpack and track the weight of the backpack.
    public void addToBackpack(Luggage l){
        backpack.add(l);
        backpackWeightGramm += l.getWeight();
    }

    //We clear the content of the backpack and reset the weight.
    public void clearBackpack(){
        backpack.clear();
        backpackWeightGramm = 0;
    }

    //We need the weight of the backpack for the Tour.sortLuggage method.
    public int getBackpackWeightGramm(){
        return backpackWeightGramm;
    }

    //We need the age for the Tour.sortLuggage method.
    public int getAge(){
        return age;
    }

    //We need the luggage of the participants to sort in Tour.sortLuggage method.
    public ArrayList<Luggage> getLuggage(){
        return backpack;
    }

    //This string returns the participant and the values of the backpack (luggage).
    @Override
    public String toString(){

        StringBuilder sb = new StringBuilder();
        sb.append(super.getName() + " (" + age + ")" + " brings ");

        if(backpack.isEmpty()){
            sb.append("nothing.");
        }

        for(int i = 0; i < backpack.size(); i++){
            if (i < backpack.size()-1){
                sb.append(backpack.get(i).getName() + " (" + backpack.get(i).getWeight() + " gramm), ");
            } else {
                sb.append(backpack.get(i).getName() + " (" + backpack.get(i).getWeight() + " gramm). ");
            }
        }

        return sb.toString();
    }
}
