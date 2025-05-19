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
    //We receive a ArrayList with the participants
    public Tour(String title, String date, String tourType, int duration, int length, Tourguide tourguide,
                ArrayList<Participants> participants) {
        this.title = title;
        this.date = date;
        this.tourType = tourType;
        this.duration = duration;
        this.length = length;
        this.tourguide = tourguide;
        this.participantsTour = participants;
    }


    //That is our sort-algorithm
    public void sortLuggage() {

        //Check if there are some participants available
        //Yes -> continue
        //No -> throw exception
        if (participantsTour.isEmpty()) {
            throw new IllegalArgumentException("There are no participants!");
        }

        //We sort the participants by age
        participantsTour.sort(Comparator.comparingInt(Participants::getAge));
        //We create a list where the luggage from all participants will be added
        ArrayList<Luggage> sortedLuggage = new ArrayList<>();

        //We iterate through all participants remove the luggage from their "backpacks" and add it to sortedLuggage
        for (Participants p : participantsTour) {
            sortedLuggage.addAll(p.getLuggage());
            p.clearLuggage();
        }

        //We sort the luggage by weight.
        sortedLuggage.sort(Comparator.comparingInt(Luggage::getWeight));
        //We create a iterator for the participants.
        Iterator<Participants> participantsIterator = participantsTour.iterator();

        //We iterate through the sortedLuggage.
        for (Luggage l : sortedLuggage) {

            //Is there a "next" participant which can receive luggage?
            //Yes -> use "addLuggage" method
            //No -> reset participants iterator and use "addLuggage" method
            if (participantsIterator.hasNext()) {
                participantsIterator = addLuggage(participantsIterator, l);
            }
            //If there is no next participant reset the iterator.
            else {
                participantsIterator = participantsTour.iterator();
                participantsIterator = addLuggage(participantsIterator, l);
            }
        }
    }


    public Iterator<Participants> addLuggage(Iterator<Participants> participantsIterator, Luggage l) {

        Participants p = participantsIterator.next();

        //Is the person under 5 years old?
        //Yes -> else if
        //No -> add luggage
        if (p.getAge() < 5) {
            p.addBackpack(l);
            return participantsIterator;
        }
        //Child is under 5 years old.
        //The luggage weighs under 5000 gramms?
        //Yes -> add luggage
        //No -> else
        else if (l.getWeight() < 5000) {
            p.addBackpack(l);
            return participantsIterator;
        }
        //Child is under 5 years old and the luggage weighs more then 5000 gramms.
        else {
            //We have to get the next participant.
            //Is there a next participant?
            //Yes -> move to the next participant and add luggage.
            //No -> else.
            if (participantsIterator.hasNext()) {
                p = participantsIterator.next();
                p.addBackpack(l);
                return participantsIterator;
            }
            //There is no next participant -> reset the iterator.
            //Add the luggage to the first participant.
            else {
                participantsIterator = participantsTour.iterator();
                p = participantsIterator.next();
                if (p.getAge() < 5) {
                    p.addBackpack(l);
                    return participantsIterator;
                }
                //If the first participant is still under 5 years, that means that all following participants
                //are < 5. That means the tour is not possible with the prepared luggage.
                else {
                    throw new IllegalArgumentException("Not possible to add the luggage to participants, because of the child safety rule");
                }
            }
        }
    }
}

