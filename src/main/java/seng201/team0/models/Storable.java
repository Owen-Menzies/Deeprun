package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Storable class to store Objects,
 * Can add, remove, get and swap Objects into and out of the data
 * Has a max size defined by the Constructor.
 */
public class Storable {
    private final List<Object> objects = new ArrayList<>();
    private final int maxSize;

    public Storable(int maxSize) {
        this.maxSize = maxSize;

    }

    // check if index is within a range of start to end
    private void withinRange(int index, int start, int end) throws IndexOutOfBoundsException{
        // checks if the index is between the start and end values inclusive
        // also checks if end > -1 which is common if size - 1 is -1
        if (index < start || index > end){
            throw new IndexOutOfBoundsException();
        }
    }
    // overload for more common 0 to end case
    private void withinRange(int index) throws IndexOutOfBoundsException{
//        checks if the index is between 0 and maxSize - 1 (4) inclusive
        if (index < 0 || index >= maxSize){
            throw new IndexOutOfBoundsException();
        }
    }

    public int getSize() {
        return objects.size();
    }

    public void addObject(Object object, int index) {
        withinRange(index,0,objects.size()-1);
        objects.set(index,object);
    }

    //  Overloading
    public void addObject(Object object) throws IndexOutOfBoundsException{

        if (objects.size() == maxSize) {
            throw new IndexOutOfBoundsException("Storable is Full");
        }
        objects.add(object);

    }

    public Object removeObject(int index) throws IndexOutOfBoundsException{
        withinRange(index,0,objects.size()-1);
        return objects.remove(index);

    }


    public List<Object> getObjects(){
        return objects;
    }

    // overloading
    public Object getObject(int index) throws IndexOutOfBoundsException{
        withinRange(index);
        return objects.get(index);
    }

    /**
     * Swap an Object in storage, returns the Object that is currently in storage.
     * @param index index of desired Object to swap
     * @param object Object desired to store
     * @return Object in the desired index
     */
    public Object swapObject(int index, Object object){
        withinRange(index,0,objects.size()-1);
        Object currentObject = getObject(index);
        addObject(object,index);
        return currentObject;
    }

    public int getMaxSize() {
        return maxSize;
    }
    public List<Object> getAllObjects(){
        return objects;
    }
}
