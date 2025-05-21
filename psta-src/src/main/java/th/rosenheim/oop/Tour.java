package th.rosenheim.oop;

import th.rosenheim.oop.interfaces.TourInterface;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

//This is the class where we create and manage the tour and its participants.
public class Tour implements TourInterface {

    private String title;
    private String date;
    private String tourType;
    private int duration;
    private int length;
    private Tourguide tourguide;
    private ArrayList<Participants> participantsTour;
    private StringBuilder preSort;
    private StringBuilder duringSort;
    private StringBuilder afterSort;

    //Thats the constructor which receives the needed attributes for the tour.
    //We receive a ArrayList with the participants.
    public Tour(String title, String date, String tourType, int duration, int length, Tourguide tourguide) {
        this.title = title;
        this.date = date;
        this.tourType = tourType;
        this.duration = duration;
        this.length = length;
        this.tourguide = tourguide;
        participantsTour = new ArrayList<>();
        this.preSort = tourToString();
        this.duringSort = new StringBuilder();
        this.afterSort = new StringBuilder();
    }

    //Adding a participant to the tour.
    public void addParticipant(Participants p) {
        participantsTour.add(p);
        preSort.append("- " + p + "  \n");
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

        //We sort the luggage by weight and save it into a StringBuilder
        sortedLuggage.sort(Comparator.comparingInt(Luggage::getWeight).reversed());
        duringSort.append("### Luggage is sorted by weight:  \n");
        for (Luggage l : sortedLuggage) {
            duringSort.append(l);
        }
        duringSort.append("\n \n");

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

        //After sorting all luggage and adding it to the participants we want to save it in the StringBuilder.
        duringSort.append("  \n");
        afterSort.append(tourToString());
    }

    //String Dokumentation fehlt!!!!!
    //We add here the sorted luggage.
    public Iterator<Participants> addSortedLuggage(Iterator<Participants> participantsIterator, Luggage l) {

        //We save the next participant to p.
        Participants p = participantsIterator.next();

        //Is the person > 14 years old?
        //Yes -> add luggage
        //No -> else if
        if (p.getAge() > 14) {
            p.addToBackpack(l);
            duringSort.append("- " + p.getName() + " takes " + l.getName() + " with " + l.getWeight() + " gramm  \n");
            return participantsIterator;
        }
        //Child is <= 14 years old.
        //The luggage and the backpack weighs unter 5000 gramm AND the child is older than 5?
        //Yes -> add luggage
        //No -> else
        else if (p.getAge() > 5 && l.getWeight() < 5000 && p.getBackpackWeightGramm() < 5000) {
            p.addToBackpack(l);
            duringSort.append("- " + p.getName() + " takes " + l.getName() + " with " + l.getWeight() + " gramm  \n");
            return participantsIterator;
        }
        //Child is <= 5 years old or its between 6 and 14 but has a backpack weight more than 5000 gramms.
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

    //This method how the tour will be printed.
    public StringBuilder tourToString() {
        StringBuilder sb = new StringBuilder();

        sb.append("# \uD83E\uDD7E Tour: " + title + "  \n");
        sb.append("\uD83D\uDCC5 Date: " + date + "  \n");
        sb.append("\uD83E\uDDED Type: " + tourType + "  \n");
        sb.append("\uD83D\uDD52 Duration " + duration + " hour(s)  \n");
        sb.append("\uD83D\uDCCF Length: " + length + " kilometers  \n");
        sb.append("\uD83D\uDC65 Participants: " + "  \n");

        for (Participants p : participantsTour) {
            sb.append("- " + p + "  \n");
        }

        sb.append("    \n");
        return sb;
    }

    //We create here the markdown file
    public void createMarkdown() {

        //We "combine" the StringBuilder objects for pre-, during- and afterSort.
        StringBuilder fullTour = new StringBuilder();
        fullTour.append(preSort + "\n");
        fullTour.append(duringSort);
        fullTour.append(afterSort + "**We sorted and assigned the luggage according to our safety rule!**  \n");

        //We create here the markdown file.
        //If it catches a IOException, then it will printStackTrace.
        try {
            java.nio.file.Path outputDir = java.nio.file.Paths.get("output");
            if (!java.nio.file.Files.exists(outputDir)) {
                java.nio.file.Files.createDirectories(outputDir);
            }
            java.nio.file.Files.write(java.nio.file.Paths.get("output/" + title + "_" + date + ".md"), fullTour.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        } catch (IOException e) {
            e.printStackTrace();
        }

        //This prints the whole info to the console
        System.out.println(fullTour.toString());
        System.out.println("MARKDOWN CREATED!!");
    }
}

