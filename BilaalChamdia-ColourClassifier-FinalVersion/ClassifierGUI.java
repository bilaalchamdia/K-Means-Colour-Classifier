import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.event.*;
import javafx.scene.canvas.*;
import javafx.scene.paint.Color;


/**
 * This class sets up all the GUI components and handles GUI events, e.g., button clicks.
 *
 * @author Jeffery Raphael
 * @version 2025.10.28.10.56
 */
public class ClassifierGUI implements EventHandler<ActionEvent> {
    
    private Label lbK = new Label("K Means: ");
    private Label lbColour = new Label("Colour: ");
    private Label lbRValue = new Label("Red: ");
    private Label lbBValue = new Label("Blue: ");
    private Label lbGValue = new Label("Green: ");

    private TextField tfK;
    private TextField tfRValue;
    private TextField tfGValue;
    private TextField tfBValue;    
    private TextField tfColour;  
    
    private Canvas canvas1, canvas2;    
    private GraphicsContext gc1, gc2;
    
    private ColourPalette testSet;
    private KMeansClassifier kmc;
    private ColourPalette unlabelledSet;
    
    
    /**
     * Constructor for objects of class ClassifierGUI
     */
    public ClassifierGUI() {
        
        tfK = new TextField("2");
        tfK.setMaxWidth(40);
        
        tfRValue = new TextField("255");
        tfRValue.setEditable(false);
        tfRValue.setMaxWidth(50);
        
        tfGValue = new TextField("255");
        tfGValue.setEditable(false);
        tfGValue.setMaxWidth(50);
        
        tfBValue = new TextField("255");
        tfBValue.setEditable(false);
        tfBValue.setMaxWidth(50);
        
        tfColour = new TextField("Default");
        tfColour.setEditable(false);
        tfColour.setMaxWidth(100);
        
        canvas1 = new Canvas(235,190);
        canvas2 = new Canvas(235,190);
        gc1 = canvas1.getGraphicsContext2D();
        gc2 = canvas2.getGraphicsContext2D();
        
        ColourFileReader cfr = new ColourFileReader();
        testSet = cfr.loadColours("test-set.csv");
        unlabelledSet = cfr.loadColours("dataset-unlabelled.csv");
        kmc = new KMeansClassifier("dataset-unlabelled.csv");
        
        
        //This calls to the 'action' method immediately as the program is
        //opened, so that the default value for black can be shown
        action(null);
        
    }

    
    /**
     * This method produces the main Pane which holds on GUI elements that you see
     * in the application window
     */
    public BorderPane getMainPane() {
        
        BorderPane borderPane = new BorderPane();
        borderPane.setTop(getTextFields());
        borderPane.setCenter(getCanvas());
        borderPane.setBottom(getControls());
        
        return borderPane;
    }
    

    /**
     * This method produces an HBox with two canvases.  The canvases are the two coloured rectangles.
     */
    private HBox getCanvas() {
        
        HBox hbox = new HBox(10);
        hbox.setPadding(new Insets(10, 10, 10, 10));
        
        hbox.getChildren().addAll(canvas1, canvas2);
        return hbox;
    }
    
    
    /**
     * This method sets up the fields, run button and k text field, shown at the top 
     * of the application
     */
    private VBox getTextFields() {

        Button runKMeans = new Button("Run");
        runKMeans.setOnAction(this);
        
        HBox hbox1 = new HBox(10);
        hbox1.setPadding(new Insets(10, 10, 0, 20));
        hbox1.getChildren().addAll(lbK, tfK, runKMeans);
        
        HBox hbox2 = new HBox(10);
        hbox2.setPadding(new Insets(10, 20, 10, 20));
        hbox2.getChildren().addAll(lbColour, tfColour, lbRValue, tfRValue, lbGValue, tfGValue, lbBValue, tfBValue);
        
        VBox vbox = new VBox(5);
        vbox.getChildren().addAll(hbox1, hbox2);
        
        return vbox;
    }
    

    /**
     * This method produces an HBox with the buttons that appear at the botton of the application.
     */
    private HBox getControls() {

        Button firstButton = new Button("First");
        Button prevButton = new Button("Previous");
        Button nextButton = new Button("Next");
        Button lastButton = new Button("Last");
        
        firstButton.setOnAction(this);
        prevButton.setOnAction(this);
        nextButton.setOnAction(this);
        lastButton.setOnAction(this);        
        
        HBox hbox = new HBox(10);
        hbox.setPadding(new Insets(10, 10, 10, 150));        
        hbox.getChildren().addAll(firstButton, prevButton, nextButton, lastButton);
        
        return hbox;
    }

    /**
     * Handles click events, i.e., executed when button is clicked.
     */
    @Override
    public void handle(ActionEvent actionEvent) {
        String text = ((Button)actionEvent.getSource()).getText();
        
        Colour colour;
        
        switch(text) {
            case "First":
            colour = testSet.getFirst();
            action(colour);
                break;
                
            case "Previous":
            colour = testSet.getPrevious();
            action(colour);
                break;
                
            case "Next":
            colour = testSet.getNext();
            action(colour);
                break;
                
            case "Last":
            colour = testSet.getLast();
            action(colour);
                break;
                
            case "Run":
            //'k' is set to an integer, so that we can run the algorithm 
            int k = Integer.parseInt(tfK.getText());
            
            //This tells the user to use a smaller value if their input is too large
            //in order to mitigate errors
            if(k >= unlabelledSet.getSize()){
            System.out.println("This value is too large, try a smaller value");
            return;
            }
            
            kmc.run(k);
            action(testSet.getCurrent());
                break; 
                
            default:
                System.out.println("Unknown Event");
        }
    }

    
    /**
     * This method loads the test set (of colours) and initialises the K-Means algorithm data set
     * It also fills the second canvas (i.e., colour representation of the centroid) to black
     */
    private void iniKMeans() {
        
        kmc = new KMeansClassifier("dataset-unlabelled.csv");
        
        Centroid centroid = kmc.classify(testSet.getFirst());
        
        int x = (int) Math.round(centroid.getR());
        int y = (int) Math.round(centroid.getG());
        int z = (int) Math.round(centroid.getB());
        
        gc2.setFill(Color.rgb(x,y,z));
        gc2.fillRect(0, 0, canvas2.getWidth(), canvas2.getHeight());
    }
    
    
    /**
     * This method is called with a navigation button is pressed.  It fills in the 
     * colours of the two canvases.  The canvas on the left is the current colour
     * and the colour on the right is the cluster it belongs to.
     * The colour of the right canvas is determined by the classifier.
     */
    public void action(Colour colour) {     
        //This allows the default value of black to show up immediately as the 
        //program is opened
        if(colour==null){
        colour = testSet.getFirst();
        kmc.run(2);
        }
        
        tfColour.setText(colour.getLabel());
        tfRValue.setText(String.valueOf(colour.getR()));
        tfGValue.setText(String.valueOf(colour.getG()));
        tfBValue.setText(String.valueOf(colour.getB()));
        
        //This sets the left canvas to the current colour
        gc1.setFill(Color.rgb(colour.getR(),colour.getG(),colour.getB()));
        gc1.fillRect(0, 0, canvas1.getWidth(), canvas1.getHeight());
        
        Centroid centroid = kmc.classify(colour);
        
        //centroids is casted to ints so they can be used in the algorithm
        int x = (int) Math.round(centroid.getR());
        int y = (int) Math.round(centroid.getG());
        int z = (int) Math.round(centroid.getB());
        
        //This sets the right canvas to the average colour
        gc2.setFill(Color.rgb(x,y,z));
        gc2.fillRect(0, 0, canvas2.getWidth(), canvas2.getHeight());
    }       
}
