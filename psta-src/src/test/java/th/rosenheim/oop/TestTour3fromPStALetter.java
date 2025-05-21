package th.rosenheim.oop;

import org.junit.jupiter.api.Test;

public class TestTour3fromPStALetter {

    @Test
    public void prepareTour3(){

        //Create tour.
        Tour tour3 = new Tour("Simsee-Tour", "30.05.2025", "Extreme Tour", 3, 45, new Tourguide("Nicolas"));

        //List of participants.
        Participants lena = new Participants("Lena", 9);
        Participants mila = new Participants("Mila", 34);
        Participants ben = new Participants("Ben", 6);
        Participants tobias = new Participants("Tobias", 12);
        Participants ella = new Participants("Ella", 5);

        //List of luggage.
        Luggage proteinBar = new Luggage("protein bar", 400);
        Luggage bottleOfWater = new Luggage("bottle of water", 1500);
        Luggage hikingJacket = new Luggage("hiking jacket", 1000);
        Luggage rainPoncho = new Luggage("rain poncho", 500);
        Luggage thermosFlaskWithTea = new Luggage("Thermos flask with tea",1200);
        Luggage sandwiches = new Luggage("Sandwiches", 700);
        Luggage fruitBox = new Luggage("fruit box", 1100);
        Luggage hikingGuide = new Luggage("hiking guide", 200);
        Luggage twoBottlesOfWater = new Luggage("two bottles of water", 1500);
        Luggage oreos = new Luggage("Oreos", 300);
        Luggage cap = new Luggage("Cap", 200);
        Luggage firstAidKit = new Luggage("first aid kit", 1000);
        Luggage camera = new Luggage("camera", 900);
        Luggage twoBigBottlesOfWater = new Luggage("two Bottles of water", 3000);
        Luggage fruit = new Luggage("fruit", 500);
        Luggage jacket = new Luggage("jacket", 1500);
        Luggage teddyBear = new Luggage("teddy bear", 300);

        //Add Luggage to Kathrin
        mila.addToBackpack(proteinBar);
        mila.addToBackpack(bottleOfWater);
        mila.addToBackpack(hikingJacket);
        mila.addToBackpack(rainPoncho);
        mila.addToBackpack(thermosFlaskWithTea);
        mila.addToBackpack(sandwiches);
        mila.addToBackpack(fruitBox);
        mila.addToBackpack(hikingGuide);
        mila.addToBackpack(twoBottlesOfWater);
        mila.addToBackpack(oreos);
        mila.addToBackpack(cap);
        mila.addToBackpack(firstAidKit);
        mila.addToBackpack(camera);
        mila.addToBackpack(twoBigBottlesOfWater);
        mila.addToBackpack(fruit);
        mila.addToBackpack(jacket);
        mila.addToBackpack(teddyBear);

        //Add Participants to tour.
        tour3.addParticipant(lena);
        tour3.addParticipant(mila);
        tour3.addParticipant(ben);
        tour3.addParticipant(tobias);
        tour3.addParticipant(ella);

        //Sort algorithm
        tour3.sortLuggage();

        //Create Markdown
        tour3.createMarkdown();
    }
}
