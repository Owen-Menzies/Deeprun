package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;

public class Storable {
    private int size;
    private final List<Object> objects = new ArrayList<>();
    private int maxSize;
    public Storable(int maxSize) {
        this.size = 0;
        this.maxSize = maxSize-1;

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
        if (index < 0 || index > maxSize){
            throw new IndexOutOfBoundsException();
        }
    }


    public void addObjectToStorage(Object object, int index) {
        withinRange(index,0,size-1);
        objects.set(index,object);
    }

    //  Overloading
    public void addObjectToStorage(Object object) throws IndexOutOfBoundsException{

        if (size > maxSize) {
            throw new IndexOutOfBoundsException("Storable is Full");
        }
        size += 1;
        objects.add(object);

    }

    public void removeObject(int index) throws IndexOutOfBoundsException{
        withinRange(index,0,size-1);
        objects.remove(index);
        size -= 1;
    }


    public List<Object> getObjects(){
        return objects;
    }

    // overloading
    public Object getObject(int index) throws IndexOutOfBoundsException{
        withinRange(index);
        return objects.get(index);
    }

    public Object swapObject(int index, Object object){
        withinRange(index,0,size-1);
        Object currentObject = getObject(index);
        addObjectToStorage(object,index);
        return currentObject;
    }


}
