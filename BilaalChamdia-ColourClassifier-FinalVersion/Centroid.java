
/**
 * This class represents the centre of a cluster
 *
 * @author Jeffery Raphael
 * @version 2025.10.28.10.56
 */
public class Centroid {

    private double r, g, b;
    private int count, totalR, totalG, totalB;
    private int id;

    
    /**
     * Constructor for objects of class Centroid
     */
    public Centroid(int id, double r, double g, double b) {
        this.id = id;
        this.r = r;
        this.g = g;
        this.b = b;
        
        totalR = 0;
        totalG = 0;
        totalB = 0;
        count = 0;
    }
    
    
    /**
     * Returns id of cluster
     */
    public int getId() {
        return id;
    }
    
    
    /**
     * Returns x-component of centre
     */
    public double getR() {
        return r;
    }
    

    /**
     * Returns y-component of centre
     */    
    public double getG() {
        return g;
    }


    /**
     * Returns z-component of centre
     */    
    public double getB() {
        return b;
    }
    

    /**
     * Distance between two-points formula.  Extended to 3D.
     */
    public double distance(Colour colour) {
        
        double rd = Math.pow(r - colour.getR(), 2);
        double gd = Math.pow(g - colour.getG(), 2);
        double bd = Math.pow(b - colour.getB(), 2);        
        
        return Math.sqrt(rd + gd + bd);
    }
    
    
    /**
     * The centre of a cluster is the mean of the elements (colours) assigned to the cluster.
     * This method is used to keep a summation of the colours assigned to the cluster.
     */
    public void add(int r, int g, int b) {
        count++;
        totalR = totalR + r;
        totalG = totalG + g;
        totalB = totalB + b;    
    }
    

    /**
     * This method finds the centre, mean of elements, of the cluster
     */    
    public void updateCentre() {
        r = totalR / count;
        g = totalG / count;
        b = totalB / count;       
    }
    
    
    /**
     * Resets totals & counts
     */
    public void reset() {
        totalR = 0;
        totalG = 0;
        totalB = 0;
        count = 0;          
    }
}
