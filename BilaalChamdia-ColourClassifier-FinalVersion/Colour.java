
/**
 * This class represents a colour as an RGB value.
 * It also contains fields/methods to help with clustering.
 *
 * @author Jeffery Raphael
 * @version 2025.10.28.10.56
 */
public class Colour {

    private int r, g, b;
    private int cluster;
    private String label;

    
    /**
     * Constructor for objects of class Point
     */
    public Colour(String label, int r, int g, int b) {
        cluster = -1;
        this.label = label;
        this.r = r;
        this.g = g;
        this.b = b;
    }


    /**
     * Returns the red value of the colour
     */
    public int getR() {
        return r;
    }
    
    
    /**
     * Returns the green value of the colour
     */
    public int getG() {
        return g;
    }


    /**
     * Returns the blue value of the colour
     */    
    public int getB() {
        return b;
    }
    

    /**
     * Returns the cluster id of the cluster the colour belongs to
     * This is only used for clustering
     */
    public int getCluster() {
        return cluster;
    }
    

    /**
     * Sets the cluster id (value)
     */
    public void setCluster(int c) {
        cluster = c;
    }
    

    /**
     * Returns the label value; this will be the colour's name if it's known.
     */    
    public String getLabel() {
        return label;
    }
}
