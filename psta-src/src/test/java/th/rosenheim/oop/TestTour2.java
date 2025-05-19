package th.rosenheim.oop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class TestTour2 {
    Tour tour2;

    @Test
    public void prepareTour2(){

        //Create tour.
        tour2 = new Tour("Simsee-Tour", "30.05.2025", "Extreme Tour", 3, 45, new Tourguide("Nicolas"));

        //List of participants.
        Participants kathrin = new Participants("Kathrin", 24);
        Participants aleks = new Participants("Aleks", 26);
        Participants jan = new Participants("Jan", 35);
        Participants carl = new Participants("Carl", 22);

        //List of luggage.
        Luggage iPad = new Luggage("iPad Pro", 600);
        Luggage macBook = new Luggage("MacBook Pro", 2000);
        Luggage mouse = new Luggage("Mouse", 100);
        Luggage water = new Luggage("Water", 1500);
        Luggage shoes = new Luggage("Spare Shoes", 300);
        Luggage umbrella = new Luggage("Umbrella", 200);
        Luggage blanket = new Luggage("Blanket", 100);
        Luggage rope = new Luggage("Rope", 2000);
        Luggage disinfectant = new Luggage("Disintfectant", 50);
        Luggage bike = new Luggage("Bike", 20000);
        Luggage tent = new Luggage("Tent", 5000);
        Luggage soundsystem = new Luggage("Soundsystem", 10000);
        Luggage powerBank = new Luggage("Power Bank", 8000);

        //Add Luggage to Kathrin
        kathrin.addBackpack(iPad);
        kathrin.addBackpack(macBook);
        kathrin.addBackpack(mouse);

        //Add luggage to Aleksandars backpack.
        aleks.addBackpack(water);
        aleks.addBackpack(shoes);
        aleks.addBackpack(umbrella);
        aleks.addBackpack(blanket);
        aleks.addBackpack(rope);
        aleks.addBackpack(disinfectant);

        //Add luggage to Jans backpack.
        jan.addBackpack(bike);
        jan.addBackpack(tent);

        //Add luggage to Carls backpack.
        carl.addBackpack(soundsystem);
        carl.addBackpack(powerBank);


        //Add Participants to tour.
        tour2.addParticipant(kathrin);
        tour2.addParticipant(aleks);
        tour2.addParticipant(jan);
        tour2.addParticipant(carl);
    }

    @Test
    public void sortTour2(){

        tour2.sortLuggage();



    }

}
