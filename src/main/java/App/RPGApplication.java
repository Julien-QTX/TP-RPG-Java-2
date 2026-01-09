package main.java.App;

import main.java.MVC.Controller.MainController;
import main.java.MVC.Model.GameModel;
import main.java.MVC.View.MainView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class RPGApplication extends Application {

    private static final int WINDOW_WIDTH = 1200;
    private static final int WINDOW_HEIGHT = 800;
    private static final String APP_TITLE = "Générateur de Personnages RPG";

    @Override
    public void start(Stage primaryStage) {
        try {
            GameModel model = new GameModel();

            MainView view = new MainView();

            MainController controller = new MainController(model, view);

            Scene scene = new Scene(view.getRoot(), WINDOW_WIDTH, WINDOW_HEIGHT);


            primaryStage.setTitle(APP_TITLE);
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(1000);
            primaryStage.setMinHeight(600);

            primaryStage.getIcons().add(new Image(getClass().getResourceAsStream("/images/icon.png")));

            primaryStage.show();

            System.out.println("✓ Application JavaFX démarrée avec succès");

        } catch (Exception e) {
            System.err.println("✗ Erreur lors du démarrage de l'application:");
            e.printStackTrace();
        }
    }

    @Override
    public void stop() {

        System.out.println(" Fermeture de l'application...");
    }

    public static void main(String[] args) {
        launch(args);
    }
}