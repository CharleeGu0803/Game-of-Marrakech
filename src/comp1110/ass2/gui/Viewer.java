package comp1110.ass2.gui;

import comp1110.ass2.Assam;
import comp1110.ass2.Board;
import comp1110.ass2.Player;
import comp1110.ass2.util.Constants;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Viewer extends Application {

    private static final int VIEWER_WIDTH = 1200;
    private static final int VIEWER_HEIGHT = 700;
    private static final double SIDE_LENGTH = 70.0;
    private static final double GAP_LENGTH = SIDE_LENGTH/20;


    private final Group root = new Group();
    private final Group controls = new Group();
    private TextField boardTextField;//refresh中输入的字符串
    private Square[][] squares = new Square[7][7];  //Added this 2D array to store Square objects
    private Assam self= new Assam();
    private GridPane gridPane = new GridPane();//
    private void handleSquareClick(Square square) {
        square.setFill(Color.BLUE); //每个方框点击一下方块会变色
    }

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
//        ImageView imageBackground = new ImageView(new Image("comp1110/ass2/Image/Background.png"));
/***
 * Fill each grid with colors in order
 */
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                String s;
                Board board = new Board();
                board.squareString(new Assam().getGameString());//gamestring in the assam class, get that data and break it down into squarestring
                s = board.getValuesList().get(i * 7 + j);
                char c = s.charAt(0);
                Color color = getColorByRugChar(c);
                squares[j][i].setFill(color);//Color each grid in order
            }
        }
        //防止四个角色图片
        root.getChildren().add(createCharacterImage("cyanCharacter.png",40));
        root.getChildren().add(createCharacterImage("purpleCharacter.png",190));
        root.getChildren().add(createCharacterImage("redCharacter.png",340));
        root.getChildren().add(createCharacterImage("yellowCharacter.png",490));

        ImageView imageAssam = new ImageView(new Image("Assam_S.png"));
        imageAssam.setFitWidth(70);  // Set desired width按比例缩小放大
        imageAssam.setFitHeight(70); // Set desired height
        imageAssam.setTranslateX(new Assam().getPosition().getX() * (SIDE_LENGTH+GAP_LENGTH)+65); // Position it to the right
        imageAssam.setTranslateY(new Assam().getPosition().getY() * (SIDE_LENGTH+GAP_LENGTH)+65);
        //坐标调节有问题，初始位置是(sidelength-gaplength)后续要修改
//        imageAssam.setTranslateX(100 + new Assam().getPosition().getX() * (SIDE_LENGTH + GAP_LENGTH)); // Position it based on grid
//        imageAssam.setTranslateY(100 + new Assam().getPosition().getY() * (SIDE_LENGTH + GAP_LENGTH));
        root.getChildren().add(imageAssam); // Adding it to root

        for (int i = 1; i <5; i++) {
            PlayerText playerText = new PlayerText();
            playerText.playerInfo(i);
        }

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

        //绘制棋盘7x7的正方形
        Square square;
        for (int i = 0; i < 7; i++) {//列循环
            for (int j = 0; j <7; j++) {//行内循环
                square = new Square(100+SIDE_LENGTH*i+GAP_LENGTH*i,100+SIDE_LENGTH*j+GAP_LENGTH*j,SIDE_LENGTH);
                squares[i][j] = square;
                root.getChildren().add(square);
            }
        }
        //结束
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Color getColorByRugChar(char c) {
        switch (c) {
            case 'y':
                return Color.YELLOW;
            case 'r':
                return Color.MEDIUMVIOLETRED;
            case 'p':
                return Color.MEDIUMPURPLE;
            case 'c':
                return Color.CYAN;
            default:
                return Color.LIGHTGRAY; // 默认颜色或者可以返回null
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
    class Square extends Polygon{
        private double side_length;
        private double half_side_length;
        public Square(double x,double y,double side){
            this.side_length = side;
            this.half_side_length =side/2;
            this.setLayoutX(x);
            this.setLayoutY(y);
            //正方形中心点在原点时的四个顶点的位置
            this.getPoints().addAll(new Double[]{-this.half_side_length,-this.half_side_length,//左上
                    this.half_side_length,-this.half_side_length,//右上
                    this.half_side_length,this.half_side_length,// 右下
                    -this.half_side_length,this.half_side_length,});//左下
            this.setFill(Color.LIGHTGRAY);
            this.setOnMouseClicked(e -> handleSquareClick(this));//每个格子设置点击事件
        }
    }
    //获取player在游戏中的信息
    class PlayerText extends Text{
        public Text createText( String contents, double yPosition,int playerIndex) {
        Text text = new Text();
        text.setX(VIEWER_WIDTH - 250);
        text.setY(yPosition + 150 * playerIndex);
        text.setText(contents);
        text.setFont(Font.font("Verdana", 15));
        text.setFill(Color.BLACK);
        return text;  //有写设定是不变的
        }
        public void playerInfo(int playernumber){
            //String gameString ="Pc03014iPy03014iPp03015iPr03015iA46SBr00y01r02r03c04c05p00p00n00n00n00n00n00n00n00n00n00n00n00n00n00n00n00c00c00n00n00n00n00n00n00n00n00n00n00r00r00n00n00n00n00n00n00n00n00n00n00n00n00";

            //困扰：如何聪明的拿到gamestring sos TAT（解决）

            Player p = new Player(Constants.gameString);//需要添加gameString
            int playerIndex = playernumber-1;//获取arraylist中的index


            String uname = null;
            switch (p.playColors().get(playerIndex)) {//判断player使用的颜色，用颜色作为其用户名
                case 'y':
                    uname = "Yellow";
                    break;
                case 'r':
                    uname = "Red";
                    break;
                case 'p':
                    uname = "Purple";
                    break;
                case 'c':
                    uname = "Cyan";
                    break;
            }

            Text I1 = createText("*Username: " + uname, 60,playerIndex);
            Text I2 = createText("*UserId: " + playernumber, 80,playerIndex);
            Text I3 = createText("*Residual Rugs: " + p.playRugs().get(playerIndex), 100,playerIndex);
            Text I4 = createText("*Residual Dirhams: " + p.playDirhams().get(playerIndex), 120,playerIndex);
            Text I5 = createText("*State: " + p.playInGames().get(playerIndex), 140,playerIndex);
            root.getChildren().addAll(I1, I2, I3, I4, I5);
//            Text I1 = new Text();
//            I1.setX(VIEWER_WIDTH - 250);
//            I1.setY(60+150*playerIndex);
//            I1.setText("*Username: "+uname);
//            I1.setFont(Font.font("Verdana",15));
//            I1.setFill(Color.BLACK);
//
//            Text I2 = new Text();
//            I2.setX(VIEWER_WIDTH - 250);
//            I2.setY(80+150*playerIndex);
//            I2.setText("*UserId: "+ playernumber);
//            I2.setFont(Font.font("Verdana",15));
//            I2.setFill(Color.BLACK);
//
//            Text I3 = new Text();
//            I3.setX(VIEWER_WIDTH - 250);
//            I3.setY(100+150*playerIndex);
//            I3.setText("*Residual Rugs: "+p.playRugs().get(playerIndex));
//            I3.setFont(Font.font("Verdana",15));
//            I3.setFill(Color.BLACK);
//
//            Text I4 = new Text();
//            I4.setX(VIEWER_WIDTH - 250);
//            I4.setY(120+150*playerIndex);
//            I4.setText("*Residual Dirhams: "+p.playDirhams().get(playerIndex));
//            I4.setFont(Font.font("Verdana",15));
//            I4.setFill(Color.BLACK);
//
//            Text I5 = new Text();
//            I5.setX(VIEWER_WIDTH - 250);
//            I5.setY(140+150*playerIndex);
//            I5.setText("*State: "+p.playInGames().get(playerIndex));
//            I5.setFont(Font.font("Verdana",15));
//            I5.setFill(Color.BLACK);

//
//            root.getChildren().add(I1);
//            root.getChildren().add(I2);
//            root.getChildren().add(I3);
//            root.getChildren().add(I4);
//            root.getChildren().add(I5);
        }
    }
}