import com.opencsv.CSVReader;
import java.util.ArrayList;
import java.net.URL;
import java.io.FileReader;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;


/**
 * Reads csv file and creates a ColourPalette object
 *
 * @author Jeffery Raphael
 * @version 2025.10.28.10.56
 */
public class ColourFileReader {

    /**
     * This methods opens a csv file, parses it and produces a palette of colours.
     * The csv file should contain 3 numbers (separated by commas) on each line; no headers
     */
    public ColourPalette loadColours(String fileName) {
        
        ColourPalette colours = new ColourPalette();
        
        try{
            URL url = getClass().getResource(fileName);
            CSVReader reader = new CSVReader(new FileReader(new File(url.toURI()).getAbsolutePath()));
            String[] line;

            while ((line = reader.readNext()) != null) {
                String label = line[0];
                int red = convertInt(line[1]);
                int blue = convertInt(line[2]);
                int green = convertInt(line[3]);

                Colour colour = new Colour(label, red, blue, green);
                colours.add(colour);
            }
        } catch(IOException | URISyntaxException e) {
            System.out.println("Error: Something went wrong creating the colour palette");
            e.printStackTrace();
        }
 
        return colours;
    }
    
    
    /**
     *
     * @param intString the string to be converted to Integer type
     * @return the Integer value of the string, or -1 if the string is
     * either empty or just whitespace
     */
    private Integer convertInt(String intString) {
        if(intString != null && !intString.trim().equals("")){
            return Integer.parseInt(intString);
        }
        return -1;
    }    
}
