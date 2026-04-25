package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;

public class Party {
    private int size;
    private final List<Adventurer> party = new ArrayList<>();

    public Party() {
        this.size = 0;


    }

    // check if index is within a range of start to end
    private void withinRange(int index, int start, int end) throws IndexOutOfBoundsException{
        // checks if the index is between the start and end values inclusive
        if (index < start || index > end){
            throw new IndexOutOfBoundsException();
        }
    }
    // overload for more common 0 to end case
    private void withinRange(int index) throws IndexOutOfBoundsException{
//         checks if the index is between 0 and 4 inclusive
        if (index < 0 || index > 4){
            throw new IndexOutOfBoundsException();
        }
    }


    public void addAdventurerToParty(Adventurer adventurer, int index) {
        withinRange(index,0,size-1);
        party.set(index,adventurer);
    }

    //  Overloading
    public void addAdventurerToParty(Adventurer adventurer) throws IndexOutOfBoundsException{

        if (size >= 5) {
            throw new IndexOutOfBoundsException("Party is Full");
        }
        size += 1;
        party.add(adventurer);

    }

    public void removeAdventurer(int index) throws IndexOutOfBoundsException{
        withinRange(index,0,size-1);
        party.remove(index);
    }


    public List<Adventurer> getParty(){
        return party;
    }

    // overloading
    public Adventurer getParty(int index) throws IndexOutOfBoundsException{
        withinRange(index);
        return party.get(index);
    }

    public Adventurer swapAdventurer(int index, Adventurer adventurer){
        withinRange(index,0,size-1);
        Adventurer currentAdventurer = getParty(index);
        addAdventurerToParty(adventurer,index);
        return currentAdventurer;
    }


}
