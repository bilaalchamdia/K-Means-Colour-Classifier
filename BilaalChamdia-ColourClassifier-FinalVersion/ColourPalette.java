import java.util.ArrayList;
import java.util.*;


/**
 * Collection of colours
 *
 * @author Jeffery Raphael
 * @version 2025.10.28.10.56
 */
public class ColourPalette {
   
    private ArrayList<Colour> colours;
    private int index = 0;


    /**
     * Constructor for objects of class ColourPalette
     */    
    public ColourPalette() {
        colours = new ArrayList<Colour>();
    }
    
    
    /**
     * Returns i-th colour from this palette.
     */
    public Colour get(int i) {
        return colours.get(i);
    }


    /**
     * Returns the size of the palette.
     */    
    public int getSize() {
        return colours.size();
    }

    
    /**
     * Adds a colour to the palette
     */
    public void add(Colour colour) {
        colours.add(colour);
    }


    /**
     * Returns the current colour; this is determined by the value of index
     * which is an internal pointer.
     */
    public Colour getCurrent() {
        return colours.get(index);
    }
    
    
    /**
     * Returns the first colour
     */
    public Colour getFirst() {
        index = 0;
        return colours.get(0);
    }
    
    
    /**
     * Moves the pointer back and returns the current colour
     */
    public Colour getPrevious() {
        index = index - 1;
        
        if (index < 0)
            index = 0;
            
        return colours.get(index);
    }


    /**
     * Returns the last colour
     */
    public Colour getLast() {
        index = colours.size() - 1;
        return colours.get(index);
    }

   
    /**
     * Moves the pointer forward and returns the current colour
     */    
    public Colour getNext() {
        index = index + 1;
        
        if (index >= colours.size())
            index = colours.size() - 1;
            
        return colours.get(index);
    }
    
    
    /**
     * Returns a list of n random colours
     */
    public List<Colour> random(int n) {
        ArrayList<Colour> copy = (ArrayList<Colour>) colours.clone();
        Collections.shuffle(copy);
        
        return copy.subList(0, n);
    }  
}