package th.rosenheim.oop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class TestTour1 {

    @Test
    public void prepareTour1(){

        //Create tour.
        Tour tour1 = new Tour("Kampenwand - Tour", "15.08.2024", "Family hiking Tour", 4, 20, new Tourguide("Jerry"));


        //List of participants.
        Participants kathrin = new Participants("Kathrin", 24);
        Participants aleks = new Participants("Aleks", 26);
        Participants jan = new Participants("Jan", 35);
        Participants carl = new Participants("Carl", 22);
        Participants jonas = new Participants("Jonas", 4);
        Participants janni = new Participants("Janni", 3);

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

        //Add luggage to Kathrins backpack.
        kathrin.addToBackpack(iPad);
        kathrin.addToBackpack(macBook);
        kathrin.addToBackpack(mouse);
        kathrin.addToBackpack(water);
        kathrin.addToBackpack(shoes);

        //Add luggage to Aleksandars backpack.
        aleks.addToBackpack(soundsystem);

        //Add luggage to Jans backpack.
        jan.addToBackpack(bike);
        jan.addToBackpack(rope);

        //Add luggage to Carls backpack.
        carl.addToBackpack(powerBank);
        carl.addToBackpack(tent);

        //Add luggage to Jonas backpack.
        jonas.addToBackpack(umbrella);
        jonas.addToBackpack(blanket);

        //Add luggage to Jannis backpack.
        janni.addToBackpack(disinfectant);

        //Add Participants to tour.
        tour1.addParticipant(kathrin);
        tour1.addParticipant(aleks);
        tour1.addParticipant(jan);
        tour1.addParticipant(carl);
        tour1.addParticipant(jonas);
        tour1.addParticipant(janni);

        //Sort algorithm
        tour1.sortLuggage();

        //Create markdown
        tour1.createMarkdown();
    }
}
