package th.rosenheim.oop;


import java.util.ArrayList;

public class App {


    public static void main(String[] args) {
        Participants timo = new Participants("Timo", 24);
        timo.addBackpack(new Luggage("MacBook", 6000));
        timo.addBackpack(new Luggage("iPad Pro", 9000));
        timo.addBackpack(new Luggage("Mouse", 100));


        Participants patrick = new Participants("Patrick", 26);
        patrick.addToBackpack(new Luggage("Rope", 2000));
        patrick.addToBackpack(new Luggage("Bike", 20000));
        patrick.addToBackpack(new Luggage("Umbrella", 5500));

        Participants aleks = new Participants("Aleks", 3);
        aleks.addToBackpack(new Luggage("Toy", 100));


        Tour tour1 = new Tour("Test-Tour", "19.05.2024", "Easy-Tour", 1, 5, new Tourguide("Aleks"));

        tour1.addParticipant(timo);
        tour1.addParticipant(patrick);
        tour1.addParticipant(aleks);

        System.out.println(tour1);

        tour1.sortLuggage();
    }
}
