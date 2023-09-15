package comp1110.ass2.gui;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Viewer extends Application {

    private static final int VIEWER_WIDTH = 1200;
    private static final int VIEWER_HEIGHT = 700;

    private final Group root = new Group();
    private final Group controls = new Group();
    private TextField boardTextField;

    void displayState(String state) {
        // FIXME Task 5: implement the simple state viewer
        ImageView imageBackground = new ImageView(new Image("comp1110/ass2/Image/Background.png"));
        // Set the ImageView size
        imageBackground.setFitWidth(600);  // Set desired width
        imageBackground.setFitHeight(600); // Set desired height
        imageBackground.setTranslateX(100);
        imageBackground.setTranslateY(40);
        root.getChildren().add(imageBackground);

        ImageView imageCharCyan = new ImageView(new Image("comp1110/ass2/Image/cyanCharacter.png"));
        imageCharCyan.setFitWidth(130);  // Set desired width
        imageCharCyan.setFitHeight(130); // Set desired height
        imageCharCyan.setTranslateX(VIEWER_WIDTH - 400); // Position it to the right
        imageCharCyan.setTranslateY(40);
        root.getChildren().add(imageCharCyan); // Adding it to root

        ImageView imageCharPurple = new ImageView(new Image("comp1110/ass2/Image/purpleCharacter.png"));
        imageCharPurple.setFitWidth(130);  // Set desired width
        imageCharPurple.setFitHeight(130); // Set desired height
        imageCharPurple.setTranslateX(VIEWER_WIDTH - 400); // Position it to the right
        imageCharPurple.setTranslateY(190);
        root.getChildren().add(imageCharPurple); // Adding it to root

        ImageView imageChaRed = new ImageView(new Image("comp1110/ass2/Image/redCharacter.png"));
        imageChaRed.setFitWidth(130);  // Set desired width
        imageChaRed.setFitHeight(130); // Set desired height
        imageChaRed.setTranslateX(VIEWER_WIDTH - 400); // Position it to the right
        imageChaRed.setTranslateY(340);
        root.getChildren().add(imageChaRed); // Adding it to root

        ImageView imageChaYellow = new ImageView(new Image("comp1110/ass2/Image/yellowCharacter.png"));
        imageChaYellow.setFitWidth(130);  // Set desired width
        imageChaYellow.setFitHeight(130); // Set desired height
        imageChaYellow.setTranslateX(VIEWER_WIDTH - 400); // Position it to the right
        imageChaYellow.setTranslateY(490);
        root.getChildren().add(imageChaYellow); // Adding it to root

        ImageView imageAssam = new ImageView(new Image("comp1110/ass2/Image/Assam_S.png"));
        imageAssam.setFitWidth(60);  // Set desired width
        imageAssam.setFitHeight(60); // Set desired height
        imageAssam.setTranslateX(370); // Position it to the right
        imageAssam.setTranslateY(315);
        root.getChildren().add(imageAssam); // Adding it to root










        //在右侧垂直布局
        VBox vb = new VBox();
        // Add any other items you want to vb here
        root.getChildren().add(vb);
    }

    private void makeControls() {
        Label boardLabel = new Label("Game State:");
        boardTextField = new TextField();
        boardTextField.setPrefWidth(800);
        Button button = new Button("Refresh");
        button.setOnAction(e -> {
            displayState(boardTextField.getText());
        });

        HBox hb = new HBox();
        hb.getChildren().addAll(boardLabel, boardTextField, button);
        hb.setSpacing(10);
        hb.setLayoutX(50);
        hb.setLayoutY(VIEWER_HEIGHT - 50);
        controls.getChildren().add(hb);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Marrakech Viewer");
        Scene scene = new Scene(root, VIEWER_WIDTH, VIEWER_HEIGHT);
        root.getChildren().add(controls);

        makeControls();

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
