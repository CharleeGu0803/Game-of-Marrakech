package comp1110.ass2.gui;
/*
*@author1: Jiaxin Xiao
*@author2: Jing Gu
*/
import comp1110.ass2.discard.Assam;
import comp1110.ass2.manager.SceneManager;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Viewer extends Application {

    private static final int VIEWER_WIDTH = 1200;
    private static final int VIEWER_HEIGHT = 700;

    private final Group root = new Group();
    private final Group controls = new Group();
    private TextField boardTextField;//The string entered in refresh
    // refresh中输入的字符串

    private ImageView createCharacterImage(String imagePng,int imageYPosition){
        ImageView imageView = new ImageView(new Image(imagePng));
        imageView.setFitWidth(130);
        imageView.setFitHeight(130);
        imageView.setTranslateX(VIEWER_WIDTH - 400);
        imageView.setTranslateY(imageYPosition);
        return imageView;
    }
    public void displayState(String state) {
        // FIXME Task 5: implement the simple state viewer

    }

    private void makeControls() {
        Label boardLabel = new Label("Game State:");
        boardTextField = new TextField();
        boardTextField.setPrefWidth(800);
        Button button = new Button("Refresh");
        button.setOnAction(e -> {
            displayState(boardTextField.getText());
        });
//      button里面传入数据
        
        boardTextField.setText(new Assam().getGameString());
        button.setOnAction(e -> displayState(boardTextField.getText()));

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
        SceneManager.getInstance().init(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }

    class PlayerText extends Text{
        public Text createText( String contents, double yPosition,int playerIndex) {
        Text text = new Text();
        text.setX(VIEWER_WIDTH - 250);
        text.setY(yPosition + 150 * playerIndex);
        text.setText(contents);
        text.setFont(Font.font("Verdana", 15));
        text.setFill(Color.BLACK);
        return text;  //There is a write setting that is unchanged
            // 有写设定是不变的
        }
    }
}