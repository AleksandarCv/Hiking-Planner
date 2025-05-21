package th.rosenheim.oop.interfaces;

import th.rosenheim.oop.*;
import th.rosenheim.oop.Participants;
import java.util.Iterator;

public interface TourInterface {
    void addParticipant(Participants p);
    void sortLuggage();
    Iterator<Participants> addSortedLuggage(Iterator<Participants> participatnsIterator, Luggage l);
    StringBuilder tourToString();
    void createMarkdown();
}
