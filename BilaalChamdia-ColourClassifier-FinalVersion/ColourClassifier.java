import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


/**
 * This class is the main entry point for the application.
 *
 * @author Jeffery Raphael
 * @version 2025.10.28.10.56
 */
public class ColourClassifier extends Application {
    
    private ClassifierGUI gui;

    
    /**
     * The start method is the main entry point for every JavaFX application. 
     * It is called after the init() method has returned and after 
     * the system is ready for the application to begin running.
     *
     * @param  stage the primary stage for this application.
     */
    @Override
    public void start(Stage stage) {
        
        gui = new ClassifierGUI();

        // JavaFX must have a Scene (window content) inside a Stage (window)
        Scene scene = new Scene(gui.getMainPane(), 500, 350);
        stage.setTitle("Colour Classifier"); 
        stage.setResizable(false);
        stage.setScene(scene);

        // Show the Stage (window)
        stage.show();
    }
}
