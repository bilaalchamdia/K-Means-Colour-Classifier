import java.util.*;

/**
 * This class performs the K-Means algorithm.  It also stores the centre (or centroids) of 
 * the clusters
 *
 * @author Jeffery Raphael
 * @version 2025.10.28.10.56
 */
public class KMeansClassifier {

    private ColourPalette unlabelledData;
    private ArrayList<Centroid> centroids;
    
    
    /**
     * Constructor for objects of class KMeansClassifier
     */
    public KMeansClassifier(String fileName) {
        ColourFileReader cfr = new ColourFileReader();
        unlabelledData = cfr.loadColours(fileName);
        
        centroids = new ArrayList<Centroid>();
        Centroid centroid = new Centroid(0, 0, 0, 0);
        centroids.add(centroid);
    }
    


    /**
     * This method executes the K-Means algorithm.  The parameter k is the number of clusters to use.
     * Cluster centers are stored in Centroids (in an ArrayList)
     */
    public void run(int k) {
        centroids.clear();
        
        List<Colour> randomColours = unlabelledData.random(k);
        
        for (int i = 0; i < randomColours.size(); i++){
        Colour c = randomColours.get(i);
        Centroid centroid = new Centroid(i, c.getR(), c.getG(), c.getB());
        centroids.add(centroid);
        }
        
        boolean hasConverged = false;
        
        while (!hasConverged){
        hasConverged = true;
        
        for(int i = 0; i < unlabelledData.getSize(); i++){
        Colour colour = unlabelledData.get(i);
        Centroid bestCentroid = centroids.get(0);
        double bestDistance = bestCentroid.distance(colour);
        
        for(Centroid c: centroids){
        double d = c.distance(colour);
        
        if (d < bestDistance){
            bestCentroid = c;
            bestDistance = d;
        }
        }
        
        if(colour.getCluster() != bestCentroid.getId()){
        hasConverged = false; 
        }
        colour.setCluster(bestCentroid.getId());
        bestCentroid.add(colour.getR(),colour.getG(), colour.getB());
        }
        
        for(Centroid c: centroids){
        c.updateCentre();
        c.reset();
        }
        }
    }

    
    /**
     * This method classifies a colour.  That is, it returns the centroid that is closest (in distance)
     * to the colour.
     */
    public Centroid classify(Colour colour) {
        if(centroids.size() == 1){
        return centroids.get(0);
        }      
        
        Centroid bestCentroid = centroids.get(0);
        double bestDistance = bestCentroid.distance(colour);
        
        for(Centroid c : centroids){
        double distance = c.distance(colour);
        
        if(distance < bestDistance){
        bestDistance = distance;
        bestCentroid = c;
        }
        }
        
        return bestCentroid;
    }
}
