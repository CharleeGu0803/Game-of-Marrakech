package comp1110.ass2.controller;
/*
*@author1: Jiaxin Xiao
*@author2: Jing Gu
*/
import comp1110.ass2.entity.Board;
import comp1110.ass2.constant.Element;
import comp1110.ass2.entity.Assam;
import comp1110.ass2.entity.Player;
import comp1110.ass2.entity.Rug;
import comp1110.ass2.manager.SceneManager;
import comp1110.ass2.util.BoardUtil;

import comp1110.ass2.manager.GameManager;
import javafx.fxml.FXML;
import javafx.geometry.VPos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

import java.util.ArrayList;
import java.util.List;


public class GameController implements Element {
    @FXML
    public Canvas board_area;//Plate Area Drawing Board板块区域画板
    private GraphicsContext gcBoard;
    @FXML
    public Canvas assam_area;//Assam Region Drawing Board阿萨姆区域画板
    private GraphicsContext gcAssam;

    @FXML
    public Canvas click_area;//Clickable Area Drawing Board可点击区域画板
    private GraphicsContext gcClick;

    @FXML
    Canvas dice_area;
    private GraphicsContext gcDice;//Dice Drawing Board骰子画板
    @FXML
    TextField hint;
    @FXML
    Canvas player1, player2, player3, player4;
    @FXML
    Label player1Name, player1Dirham, player1RugCount;
    @FXML
    Label player2Name, player2Dirham, player2RugCount;
    @FXML
    Label player3Name, player3Dirham, player3RugCount;
    @FXML
    Label player4Name, player4Dirham, player4RugCount;

    @FXML
    Button diceBtn,leftBtn,rightBtn;

    private GameManager manager;
    private Alert alert;



    //画板点击监听
    @FXML
    void boardClick(MouseEvent event) {

        double x = event.getX();
        double y = event.getY();

        Board board = BoardUtil.getBoardByClick(x, y);

        if (board != null) {

            //Draw a rectangle around the edge of the board
            // 绘制棋盘边缘矩形
            gcClick.setStroke(Color.BURLYWOOD);
            gcClick.setLineWidth(2);
            gcClick.strokeRect(board.getLayoutX(), board.getLayoutY(), BOARD_WIDTH, BOARD_WIDTH);

            //Add the boards obtained after clicking to the cache
            // 将点击后获得的板加入缓存
            manager.addCacheBoardList(board);

        } else {
            showAlert(Alert.AlertType.ERROR, "False", "Please check the board correctly");//请正确选中板
        }

    }
    @FXML
    void diceClick() {
        manager.diceTimerStart();
    }

    @FXML
    void showGameState(){
        SceneManager.getInstance().openGameStateView();
    }

    /*
     * 转向按钮单机事件
     * Steering button standalone event
     * */
    @FXML
    void turnLeft(){
        manager.turnTo(270);
        System.out.println(123);
    }
    @FXML
    void turnRight(){
        manager.turnTo(90);
        System.out.println(123);
    }

    //Switch steering button display
    // 开关转向按钮显示
    public void switchTurnBtn(boolean off){
        leftBtn.setDisable(off);
        rightBtn.setDisable(off);
    }

    /*
     * Draws the plate, globally only once
     * 绘制板块，全局只绘制一次
     * */
    public void drawBoard(Board[][] boardArray) {

        for (Board[] boards : boardArray) {
            for (Board board : boards) {
                gcBoard.drawImage(board.getBoardImg(), board.getLayoutX(), board.getLayoutY(), BOARD_WIDTH, BOARD_WIDTH);
            }
        }

    }


    /*
     * Methods of Drawing Carpets
     * 绘制地毯方法
     * */
    public void drawRug(Rug rug) {
        if (rug.getRugImgHV().equals("h")) {
            gcBoard.drawImage(rug.getRugImg(), rug.getLayoutX(), rug.getLayoutY(), RUG_WIDTH, RUG_HEIGHT);
        }
        if (rug.getRugImgHV().equals("v")) {
            gcBoard.drawImage(rug.getRugImg(), rug.getLayoutX(), rug.getLayoutY(), RUG_HEIGHT, RUG_WIDTH);
        }
    }



    /*
     * Clear the post-click edge display
     * 清空点击后边缘显示
     * */
    public void clearClickArea() {
        gcClick.clearRect(0, 0, Element.GAME_AREA_WIDTH, Element.GAME_AREA_WIDTH);
    }


    /*
     * Drawing Assam
     * 绘制阿萨姆
     * */
    public void drawAssam(Assam assam) {
        gcAssam.clearRect(0, 0, GAME_AREA_WIDTH, GAME_AREA_WIDTH);
        gcAssam.drawImage(assam.getAsmImg(), assam.getLayoutX(), assam.getLayoutY(), ASSAM_WIDTH, ASSAM_WIDTH);
    }


    /*
     * Drawing Dice
     * 绘制骰子
     * */
    public void drawDice(int diceCount) {
        gcDice.clearRect(0, 0, 200, 200);
        Font font = Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 200);
        gcDice.setFont(font);
        Text text = new Text(String.valueOf(diceCount));
        text.setFont(font);
        // Get the width and height of the number
        // 获取数字的宽度和高度
        double numberWidth = text.getLayoutBounds().getWidth();
        double numberHeight = text.getLayoutBounds().getHeight();
        // Calculates the drawing position of the number on the Canvas, centering it horizontally and vertically.
        // 计算数字在 Canvas 上的绘制位置，使其水平垂直居中
        double x = (dice_area.getWidth() - numberWidth) / 2;
        double y = (dice_area.getHeight() - numberHeight) / 2;
        // Plotting the numbers
        // 绘制数字
        gcDice.setFill(Color.rgb(50, 155, 240));
        gcDice.setTextBaseline(VPos.TOP);
        gcDice.fillText(String.valueOf(diceCount), x, y);
    }


    /*
     * Drawing Players
     * 绘制玩家
     * */
    private List<Canvas> canvasList;
    private List<Label> labelList;

    public void drawPlayer(List<Player> playerList,Player player) {
        GraphicsContext gc2D;

        //Label Drawing Parameters
        //标签绘制参数
        int num = 0;
        for (int i = 0; i < playerList.size(); i++) {
            //Avatar Drawing
            //头像绘制
            gc2D = canvasList.get(i).getGraphicsContext2D();
            gc2D.clearRect(0,0,114,114);
            gc2D.drawImage(playerList.get(i).getPlayerImg(), 0, 0, PLAYER_WIDTH, PLAYER_WIDTH);
            if (playerList.get(i).isOver()) {
                gc2D.setFill(Color.RED);
                gc2D.setFont(Font.font(36));
                gc2D.fillText("OUT", 18, 52);
            }
            if (player!=null){

                String name = player.getName();

                if (playerList.get(i).getName().equals(name)){

                    gc2D.setStroke(Color.BLUE);
                    gc2D.setLineWidth(6);
                    gc2D.strokeRect(0,0, 114, 114);

                }

            }

            //Populate player label content
            // 玩家标签内容填充
            for (int j = num; j < labelList.size(); ) {
                labelList.get(j).setText(playerList.get(i).getName());
                labelList.get(j + 1).setText(playerList.get(i).getDirham().toString());
                labelList.get(j + 2).setText(playerList.get(i).getRugCount().toString());
                num += 3;
                break;
            }
        }
        num = 0;
    }


    /*
     * Tip message editing
     * 提示信息编辑
     * */
    public void setHint(String text) {
        hint.setText(text);
    }

    /*
     * pop-up box
     * 弹出提示框
     * */
    public void showAlert(Alert.AlertType errorType, String title, String text) {
        if(errorType == Alert.AlertType.ERROR||errorType==Alert.AlertType.INFORMATION){
            ButtonType buttonType = new ButtonType("Yes");
            alert.getButtonTypes().setAll(buttonType);
        }
        alert.setAlertType(errorType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(text);
        alert.show();
    }

    /*
     * Switchboard click
     * 开关画板点击
     * */
    public void switchClickArea(boolean b) {
        click_area.setDisable(b);
    }

    /*
     * Switch Dice Button Click
     * 开关骰子按钮点击
     * */
    public void switchDiceBtn(boolean b) {
        diceBtn.setDisable(b);
    }

    public void initialize() {

        //Brush Instantiation
        // 画笔实例化
        gcBoard = board_area.getGraphicsContext2D();
        gcAssam = assam_area.getGraphicsContext2D();
        gcClick = click_area.getGraphicsContext2D();
        gcDice = dice_area.getGraphicsContext2D();

        //non-optional element
        // 不可选元素
        hint.setEditable(false);
        diceBtn.setDisable(true);
        click_area.setDisable(true);

        //Objects are added to the collection
        // 对象加入集合
        canvasList = new ArrayList<>();
        labelList = new ArrayList<>();

        alert = new Alert(null);

        canvasList.add(player1);
        canvasList.add(player2);
        canvasList.add(player3);
        canvasList.add(player4);

        labelList.add(player1Name);
        labelList.add(player1Dirham);
        labelList.add(player1RugCount);

        labelList.add(player2Name);
        labelList.add(player2Dirham);
        labelList.add(player2RugCount);

        labelList.add(player3Name);
        labelList.add(player3Dirham);
        labelList.add(player3RugCount);

        labelList.add(player4Name);
        labelList.add(player4Dirham);
        labelList.add(player4RugCount);
        //Game Management Object Instantiation
        // 游戏管理对象实例化
        manager = new GameManager(this);
    }

}
