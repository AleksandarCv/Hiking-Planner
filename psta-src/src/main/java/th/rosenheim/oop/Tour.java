package th.rosenheim.oop;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

public class Tour {

    private String title;
    private String date;
    private String tourType;
    private int duration;
    private int length;
    private Tourguide tourguide;
    private ArrayList<Participants> participantsTour;

    //Thats the constructor which receives the needed attributes for the tour.
    //We receive a ArrayList with the participants.
    public Tour(String title, String date, String tourType, int duration, int length, Tourguide tourguide){
        this.title = title;
        this.date = date;
        this.tourType = tourType;
        this.duration = duration;
        this.length = length;
        this.tourguide = tourguide;
        participantsTour = new ArrayList<>();
    }

    //Adding a participant to the tour.
    public void addParticipant(Participants p){
        participantsTour.add(p);
    }

    //That is our sort-algorithm.
    public void sortLuggage() {

        //Check if there are some participants available
        //Yes -> continue
        //No -> throw exception
        if (participantsTour.isEmpty()) {
            throw new IllegalArgumentException("There are no participants!");
        }

        //We sort the participants by age
        participantsTour.sort(Comparator.comparingInt(Participants::getAge).reversed());
        //We create a list where the luggage from all participants will be added
        ArrayList<Luggage> sortedLuggage = new ArrayList<>();
        //We iterate through all participants remove the luggage from their "backpacks" and add it to sortedLuggage
        for (Participants p : participantsTour) {
            sortedLuggage.addAll(p.getLuggage());
            p.clearBackpack();
        }

        //We sort the luggage by weight.
        sortedLuggage.sort(Comparator.comparingInt(Luggage::getWeight).reversed());
        //We print the sortedLuggage
        System.out.println("Luggage is sorted by weight: ");
        for(Luggage l : sortedLuggage){
            System.out.println(l);
        }
        System.out.println();

        //We create a iterator for the participants.
        Iterator<Participants> participantsIterator = participantsTour.iterator();
        //We iterate through the sortedLuggage.
        for (Luggage l : sortedLuggage) {
            //Is there a "next" participant which can receive luggage?
            //Yes -> use "addLuggage" method
            //No -> reset participants iterator and use "addLuggage" method
            if (participantsIterator.hasNext()) {
                participantsIterator = addSortedLuggage(participantsIterator, l);
            }
            //If there is no next participant reset the iterator.
            else {
                participantsIterator = participantsTour.iterator();
                participantsIterator = addSortedLuggage(participantsIterator, l);
            }
        }

        //We should display the result of the algorithm.
        System.out.println("We sorted and assigned the luggage according to our safety rule: ");
        System.out.println(this);
    }

    //We add here the sorted luggage.
    public Iterator<Participants> addSortedLuggage(Iterator<Participants> participantsIterator, Luggage l) {

        //We save the next participant to p.
        Participants p = participantsIterator.next();

        //Is the person >= 5 years old?
        //Yes -> add luggage
        //No -> else if
        if (p.getAge() >= 5) {
            p.addToBackpack(l);
            return participantsIterator;
        }
        //Child is under 5 years old.
        //The luggage and the backpack weighs unter 5000 gramm?
        //Yes -> add luggage
        //No -> else
        else if (l.getWeight() < 5000 && p.getBackpackWeightGramm() < 5000) {
            p.addToBackpack(l);
            return participantsIterator;
        }
        //Child is under 5 years old, the luggage and the backpack weighs more than 5000 gramms.
        else {
            //We have to get the next participant.
            //Is there a next participant?
            //Yes -> we call Tour.addSortedLuggage (recursive).
            //No -> else.
            if (participantsIterator.hasNext()) {
               return addSortedLuggage(participantsIterator, l);
            }
            //There is no next participant -> reset the iterator.
            //we call Tour.addSortedLuggage (recursive).
            else {
                participantsIterator = participantsTour.iterator();
                return addSortedLuggage(participantsIterator, l);
            }
        }
    }

    //NOCH NICHT FERTIG
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();

        for(Participants p : participantsTour){
            sb.append(p.toString() + "\n");
        }

        return sb.toString();
    }
}

