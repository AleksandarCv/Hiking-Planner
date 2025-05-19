package th.rosenheim.oop;


import java.util.ArrayList;

public class App {


    public static void main(String[] args) {
        Participants part1 = new Participants("Timo", 24);
        part1.addBackpack(new Luggage("MacBook", 2500));
        part1.addBackpack(new Luggage("iPad Pro", 1500));
        part1.addBackpack(new Luggage("Mouse", 100));

        System.out.println(part1);
    }




    public static void init() {
        System.out.println("Hello World!");
    }
}
