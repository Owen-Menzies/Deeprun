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

    /**
     * Instantiates Storable.
     * @param maxSize the maximum number of objects Storable can contain
     */
    public Storable(int maxSize) {
        this.maxSize = maxSize;

    }

    /**
     * Checks if index is within a range of start to end inclusive.
     *
     * @param index the desired index
     * @param end   the upper bound
     * @throws IndexOutOfBoundsException if index in not contained between start and end
     */
    private void withinRange(int index, int end) throws IndexOutOfBoundsException{
        // checks if the index is between the start and end values inclusive
        // also checks if end > -1 which is common if size - 1 is -1
        if (index < 0 || index > end){
            throw new IndexOutOfBoundsException();
        }
    }
    // overload for more common 0 to end case

    /**
     * Overloading for 0 to maxSize of Storable.
     * @param index the desired index
     * @throws IndexOutOfBoundsException if index is out of range
     */
    private void withinRange(int index) throws IndexOutOfBoundsException{
//        checks if the index is between 0 and maxSize - 1 (4) inclusive
        if (index < 0 || index >= maxSize){
            throw new IndexOutOfBoundsException();
        }
    }

    public int getSize() {
        return objects.size();
    }

    /**
     * Adds object to specific index, replacing what was there previously.
     * @param object the object to be added to Storable
     * @param index the index to add object to
     */
    public void addObject(Object object, int index) {
        withinRange(index, objects.size()-1);
        objects.set(index,object);
    }


    //  Overloading
    /**
     * Adds object to end of Storable.
     * @param object the object to be added
     * @throws IndexOutOfBoundsException if Storable is at it's maxSize
     */
    public void addObject(Object object) throws IndexOutOfBoundsException{

        if (objects.size() == maxSize) {
            throw new IndexOutOfBoundsException("Storable is Full");
        }
        objects.add(object);

    }

    /**
     * Removes the object at index.
     * @param index the index of the object to remove
     * @return the object removed
     * @throws IndexOutOfBoundsException if index is out of range of Storable
     */
    public Object removeObject(int index) throws IndexOutOfBoundsException{
        withinRange(index, objects.size()-1);
        return objects.remove(index);

    }

    /**
     * access a single Object in the Storable list.
     * @param index the index of the desired Object
     * @return the object at the specified index
     */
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
        withinRange(index, objects.size()-1);
        Object currentObject = getObject(index);
        addObject(object,index);
        return currentObject;
    }

    /**
     * returns all the objects in the Storable.
     * @return every object contained in the Storable
     */
    public List<Object> getAllObjects(){
        return objects;
    }
}
