package comp1110.ass2.manager;
/*
*@author1: Jiaxin Xiao
*@author2: Jing Gu
*/
import comp1110.ass2.util.AutoRobot;
import comp1110.ass2.controller.GameController;
import comp1110.ass2.Marrakech;
import comp1110.ass2.constant.Element;
import comp1110.ass2.constant.InitPlayer;
import comp1110.ass2.constant.LoadStaticRes;
import comp1110.ass2.entity.Assam;
import comp1110.ass2.entity.Board;
import comp1110.ass2.entity.Player;
import comp1110.ass2.entity.Rug;


import javafx.animation.AnimationTimer;
import javafx.scene.control.Alert;

import javafx.scene.control.ButtonType;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


//游戏管理
public class GameManager {
    private GameController controller;


    //Object Instantiation 对象实例化
    private static Assam assam;
    private static List<Player> playerList = new ArrayList<>();
    private static List<Rug> rugList = new ArrayList<>();
    private static Board[][] boardArray = new Board[7][7];


    //Board String, Carpet String
    // 板字符串，地毯字符串
    private StringBuilder assamStrings = new StringBuilder();
    private StringBuilder playerStrings = new StringBuilder();
    private StringBuilder boardStrings = new StringBuilder();
    private StringBuilder rugStrings = new StringBuilder();

    // Game String
    // 游戏字符串
    private static StringBuilder gameState = new StringBuilder();


    private AnimationTimer diceTimer; //骰子计时器
    private AnimationTimer assamTimer; //阿萨姆计时器


    private static int diceNum;//骰子点数
    private char[] turnRoundChars;//Turning direction array掉头方向数组
    private int veerNum = 0;//Turnaround array subscripts掉头数组下标
    private boolean isTurnBtnClick;//Determine if the turn button has been clicked判断转向按钮是否被点击


    private List<Player> rotatePlayerList = new ArrayList<>();//Rotation of the set of player objects轮换玩家对象集合
    private static int currPlayerNum = 0;//Current Game Player Subscript当前游戏玩家下标
    private Player currPlayer;//current player当前玩家


    private final List<Board> cacheBoardList = new ArrayList<>(2);//Mouse click: Cache board for deciding whether to place a carpet or not.
    // 鼠标点击：缓存板,用于决定是否放置地毯

    public GameManager(GameController controller) {
        this.controller = controller;
        init();
    }

    //Game Initialization
    // 游戏初始化
    private void init() {

        //Board String and Board Array Initialization
        //板字符串与板数组初始化
        boardStrings.append("B");
        for (int i = 0; i < boardArray.length; i++) {
            for (int j = 0; j < boardArray[i].length; j++) {
                boardArray[i][j] = new Board(i + "" + j + "");
            }
        }

        //Assam Message Initialization
        // 阿萨姆信息初始化
        assam = new Assam("A", "33", "S");
        //Assam Picture Assignment
        // 阿萨姆图片赋值
        assam.setAsmImg(LoadStaticRes.getAsmImgMap().get(assam.getDirection()));

        //Player information initialization
        // 玩家信息初始化
        playerList = InitPlayer.getInitPlayerList();

        //Since images can only be loaded after the scene initialization is complete, they are placed here to modify the player image
        // 由于图片只能再场景初始化完成后加载，所以放在这里修改玩家图片
        for (Player player : playerList) {
            String colorID = player.getColorID();
            if (player.isRobot()) {
                player.setPlayerImg(LoadStaticRes.getRobotImg());
            } else {
                player.setPlayerImg(LoadStaticRes.getPlayerImgMap().get(colorID));
            }
        }

        rotatePlayerList.addAll(playerList);

        controller.drawBoard(boardArray);//drawing board绘制板
        controller.drawAssam(assam);//Drawing Assam绘制阿萨姆
        controller.drawPlayer(playerList, null);//Drawing Players绘制玩家

        DiceTimer();
        AssamTimer();

        //gameStart
        gameStart();
    }


    /*
     * game launch游戏启动
     * */
    private void gameStart() {

        //Refresh String刷新字符串
        refreshGameState();

        //Cache the initial coordinates of Assam before it was moved
        // 将未移动前的阿萨姆初始坐标缓存
        assam.setCacheX(assam.getLayoutX());
        assam.setCacheY(assam.getLayoutY());

        //Responding to errors when two players are out at the same time
        // 应对同时出局两个玩家的报错
        if (currPlayerNum >= rotatePlayerList.size()) {
            currPlayerNum = rotatePlayerList.size() - 1;
        }

        //Start of the Player's Turn玩家回合开始
        currPlayer = rotatePlayerList.get(currPlayerNum);
        currPlayer.addRugID();//Carpet ID self-incrementing 1地毯ID自增1
        controller.drawPlayer(playerList, currPlayer);

        isTurnBtnClick = false;//Direction buttons replaced with unclicked方向按钮置换为未点击

        //如果玩家是人机-----Robot judgement need to be supplemented
        if (currPlayer.isRobot()) {

            controller.switchTurnBtn(true);

            //Robot steering机器人转向
            String veer = AutoRobot.autoVeer(assam, String.valueOf(gameState));
            assam.setDirection(veer);
            controller.drawAssam(assam);

            //Dice activation骰子启动
            controller.setHint("Please " + currPlayer.getName() + " start throwing the dice...");

            diceTimer.start();

        } else {
            controller.setHint("Please " + currPlayer.getName() + " start rolling the dice or choose to turn...");
            controller.switchTurnBtn(false);//Steering buttons replaced with clickable ones
            // 转向按钮置换为可点击
            controller.switchDiceBtn(false);//Dice button replaced with clickable
            // 骰子按钮置换为可点击
        }
        //Subscript replacement, if the subscript is the last player then set to 0
        // 下标置换，如果下标是最后一位玩家则置为0
        currPlayerNum += 1;
        if (currPlayerNum >= rotatePlayerList.size()) {
            currPlayerNum = 0;
        }
    }


    //Dice Timer骰子定时器
    private void DiceTimer() {

        diceTimer = new AnimationTimer() {
            int spinCount = 32;//Number of dice spins 骰子旋转次数
            int initCount = 0;
            long lastTime;

            @Override
            public void handle(long nowTime) {

                long time = nowTime - lastTime;

                if (time >= 1_000_000_000 / 16) {
                    lastTime = nowTime;

                    int diceNum = Marrakech.rollDie();
                    controller.drawDice(diceNum);

                    controller.setHint("Wait for the dice to finish spinning...");//等待骰子旋转结束...
                    initCount += 1;

                    //Determine if the number of dice rotations satisfies
                    // 判断骰子旋转次数是否满足
                    if (initCount >= spinCount) {
                        initCount = 0;
                        System.out.println(Marrakech.moveAssam(assam.getAssamStr(), diceNum));
                        GameManager.diceNum = diceNum;
                        if (assam.isAsmCrossBorder(diceNum)) {
                            turnRoundChars = assam.turnRound();
                        }

                        stop();//end of timer计时器结束
                        controller.switchDiceBtn(true);//Close throw dice button click关闭投掷骰子按钮点击
                        assamTimer.start();//Assam timer activated阿萨姆计时器启动
                    }
                }
            }
        };
    }

    //Assam Mobile Timer阿萨姆移动定时器
    private void AssamTimer() {

        assamTimer = new AnimationTimer() {

            @Override
            public void handle(long nowTime) {
                assam.asmMove();
                if (assam.isMoveDis(1)) {

                    //Assam Coordinate Cache i.e. Assam Array Coordinate Update
                    // 阿萨姆坐标缓存即阿萨姆数组坐标更新
                    assam.setCacheX(assam.getLayoutX());
                    assam.setCacheY(assam.getLayoutY());
                    assam.setAsmAryXY(assam.getLayoutX(),assam.getLayoutY());

                    controller.setHint("Waiting for Assam move to end...");//等待阿萨姆移动结束...

                    if (assam.isAsmOverflow()) {

                        if (turnRoundChars != null) {
                            assam.setDirection(String.valueOf(turnRoundChars[veerNum]));
                            veerNum++;
                            if (veerNum == turnRoundChars.length) {
                                turnRoundChars = null;
                                veerNum = 0;
                            }
                        } else {
                            diceNum -= 1;
                        }

                    } else {
                        diceNum -= 1;
                    }

                    if (diceNum == 0) {

                        stop();
                        refreshGameState();
                        //Payment Action
                        // 付款动作
                        isAsmCoverRug();
                        //刷新字符串
                        refreshGameState();

                        //Determine if the game is over after payment
                        // 付款后判断游戏是否结束
                        if (!isGameOver()) {
                            //Determine if the carpet remnant meets the placement
                            // 判断地毯剩余量是否满足放置
                            if (currPlayer.getRugCount() <= 0||currPlayer.isOver()) {//修改，玩家淘汰后不可放置地毯
                                gameStart();
                            }else {
                                //Determine if the current player is a human
                                // 判断当前玩家是否为人机
                                if (currPlayer.isRobot()) {
                                    //Get the best carpet placement
                                    // 获取最佳地毯放置
                                    String rugPlaceStr = AutoRobot.autoPlaceRug(assam, String.valueOf(gameState)).substring(3, 7);
                                    int beginRow = Integer.parseInt(rugPlaceStr.substring(0, 1));
                                    int beginCol = Integer.parseInt(rugPlaceStr.substring(1, 2));
                                    int endRow = Integer.parseInt(rugPlaceStr.substring(2, 3));
                                    int endCol = Integer.parseInt(rugPlaceStr.substring(3, 4));
                                    addCacheBoardList(boardArray[beginRow][beginCol]);
                                    addCacheBoardList(boardArray[endRow][endCol]);
                                } else {
                                    controller.setHint("Please " + currPlayer.getName() + " start placing rugs...");
                                    controller.switchClickArea(false);
                                }
                            }
                        }

                    }

                }

                controller.drawAssam(assam);
            }
        };
    }


    //Steering Button Click
    // 转向按钮点击
    public void turnTo(int angle) {
        String asmStr = Marrakech.rotateAssam(assam.getAssamStr(), angle);
        String direction = asmStr.substring(3, 4);

        assam.setDirection(direction);
        controller.drawAssam(assam);

        //Close Steering Button Click
        // 关闭转向按钮点击
        controller.switchTurnBtn(true);//The player can only choose to turn once, the player clicks once and then closes the clicking
        // 玩家只能选择一次转向，玩家点击一次后就关闭点击

        isTurnBtnClick = true;
    }

    //Dice activation
    // 骰子启动
    public void diceTimerStart() {

        if (!isTurnBtnClick) {

            //Create a confirmation prompt box
            // 创建一个确认提示框
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            ButtonType buttonTypeYes = new ButtonType("Yes");
            ButtonType buttonTypeNo = new ButtonType("No");
            alert.getButtonTypes().setAll(buttonTypeYes,buttonTypeNo);

            alert.setTitle("Tip：");//提示
            alert.setHeaderText(null);
            alert.setContentText("Are you sure you don't want to change Assam's direction?");//是否确认不转向？

            // Displays a confirmation prompt box and waits for user action
            // 显示确认提示框，并等待用户操作
            alert.showAndWait().ifPresent(response -> {
                if (response == buttonTypeYes) {
                    controller.switchTurnBtn(true);
                    // The player clicks the Confirm button
                    // 用户点击了确认按钮
                    diceTimer.start();
                }
            });
        } else {
            diceTimer.start();
        }
    }

    //Drawing Carpet Logical Judgment
    //绘制地毯逻辑判断
    public void addCacheBoardList(Board cacheBoard) {

        cacheBoardList.add(cacheBoard);

        //Mouse click twice to enter
        // 鼠标点击两次后进入
        if (cacheBoardList.size() >= 2) {

            //Clear Board Edge Rectangle
            //清除板边缘矩形
            controller.clearClickArea();

            //Get the coordinates of the board obtained by two clicks
            //获取两次点击所获得的板坐标
            StringBuilder rugPosition = new StringBuilder();
            for (Board board : cacheBoardList) {
                String aryRow = String.valueOf(board.getAryRow());
                String aryCol = String.valueOf(board.getAryCol());
                rugPosition.append(aryRow).append(aryCol);
            }

            //Create a new rug object to initially determine if the rug can be placed based on the two board coordinates
            //新建rug对象，根据两个板坐标初步判断地毯是否可以放置
            Rug rug = new Rug(currPlayer.getRugID() + "", currPlayer.getColorID().charAt(0), rugPosition.toString());

            //If img is empty then the coordinates of the two clicks are not consecutive.
            //如果img为空则说明两次点击坐标不连续
            if (rug.getRugImg() != null) {

                //Determine if a rug can be placed by using the util class
                //通过工具类判断是否可以放置地毯
                if (Marrakech.isPlacementValid(gameState.toString(), rug.getRugStr())) {

                    //Get the coordinates of the array at the beginning and end of the carpet
                    //获取地毯首尾的数组坐标
                    int begAryRow = rug.getBegAryRow();
                    int begAryCol = rug.getBegAryCol();
                    int endAryRow = rug.getEndAryRow();
                    int endAryCol = rug.getEndAryCol();

                    //Determine if a carpet ID is duplicated
                    //判断地毯ID是否重复
                    while (!Marrakech.isRugValid(String.valueOf(gameState), rug.getRugStr())) {
                        int i = Integer.parseInt(rug.getRugID());
                        rug.setRugID((i + 1) + "");

                    }

                    //Storing Carpet Objects in Collections
                    //将地毯对象存入集合
                    rugList.add(rug);

                    //Modifying array board strings
                    //修改数组板字符串
                    boardArray[begAryRow][begAryCol].setRug(rug);
                    boardArray[endAryRow][endAryCol].setRug(rug);

                    //Drawing carpets
                    //绘制地毯
                    controller.drawRug(rug);
                    //Current player carpet count minus one
                    //当前玩家地毯数量减一
                    currPlayer.setRugCount(currPlayer.getRugCount() - 1);

                    //Turning off the carpet clicks with turning on the dice button clicks
                    //关闭地毯点击与开启骰子按钮点击
                    controller.switchClickArea(true);

                    //Game Turn Rotation
                    //游戏回合轮换
                    gameStart();
                } else {
                    controller.showAlert(Alert.AlertType.ERROR, "False", "Please place the carpet correctly, the rules of placement are:：\n1.Not cover other carpets completely;\n2.Not cover Assam;\n3、The first or last part of the carpet is close to Assam, except diagonal.");
                }//请正确放置地毯，放置规则为：
                //1、不完全覆盖其他地毯
                //2、不覆盖阿萨姆
                //3、地毯首部或尾部贴靠阿萨姆，对角除外
            } else {
                controller.showAlert(Alert.AlertType.ERROR, "False", "Make sure the coordinates at the beginning and end of the carpet are logical");
                //请确保地毯首尾坐标符合逻辑
            }

            //Empty the collection of cache board objects
            // 清空缓存板对象集合
            cacheBoardList.clear();
        }


    }

    // Determine if Assam is covered in carpet and pay accordingly.
    // 判断阿萨姆是否覆盖地毯并且根据对应地毯付钱
    public void isAsmCoverRug() {

        //Get current Assam coordinates
        // 获取当前阿萨姆坐标
        int aryRow = assam.getAryRow();
        int aryCol = assam.getAryCol();

        //Get the color ID of the current Assam underbody plate
        // 获取当前阿萨姆身下板的颜色ID
        String boarID = String.valueOf(boardArray[aryRow][aryCol].getBoarID());

        //Stores strings for displaying information about the winning player and the losing player
        // 存储胜利玩家和失败玩家信息显示的字符串
        StringBuilder winPlayer = new StringBuilder();
        StringBuilder losePlayer = new StringBuilder();

        int payCont = 0;//Total amount of money paid by players
        // 玩家付钱总数

        //1、To determine whether the board exists color, if not, then skip the payment action
        //1、判断板是否存在颜色，如果不存在，则跳过支付动作
        if (!boarID.equals("n")) {

            //2、To determine whether the current player moved to the carpet of other players
            //2、判断是否当前玩家移动至其他玩家的地毯上
            if (!currPlayer.getColorID().equals(boarID)) {

                //Moving to another player's carpet during the current player's turn
                //当前玩家回合内移动至其他玩家地毯的情况
                for (Player player : rotatePlayerList) {

                    //Current player pays
                    //当前玩家付钱
                    if (player.getName().equals(currPlayer.getName())) {
                        //Player's current remaining dirhams
                        //玩家当前剩余迪拉姆
                        Integer dirham = player.getDirham();
                        //Amount to be paid by the player
                        //玩家需要支付的金额
                        int paymentAmount = Marrakech.getPaymentAmount(String.valueOf(gameState)) * Element.PAYMENT_COUNT;

                        if (dirham < paymentAmount) {
                            player.setDirham(0);
                            payCont = dirham;
                        } else {
                            player.setDirham(player.getDirham() - paymentAmount);
                            payCont = paymentAmount;
                        }
                        losePlayer.append(player.getName());
                    }


                }

                for (Player player : rotatePlayerList) {
                    //Winning player collects money
                    //获胜玩家收钱
                    if (player.getColorID().equals(boarID)) {
                        player.setDirham(player.getDirham() + payCont);
                        winPlayer.append(player.getName());
                    }

                }
            }
        }

        //Display of information after a payment action exists
        //存在支付动作后信息的显示
        if (winPlayer.length() > 0) {
            controller.showAlert(Alert.AlertType.INFORMATION, "Tip:", winPlayer.toString() + "Round win! Get" + payCont + "dirhams!" + "\n"
                    + losePlayer + "Round failed! Lost" + payCont + "dirhams！");
        }

    }


    //Determine if the game is over
    //判断游戏是否结束
    public boolean isGameOver() {

        //Remove players who are out of the game
        //剔除已出局玩家
        Iterator<Player> iterator = rotatePlayerList.iterator();
        
        while (iterator.hasNext()) {

            Player player = iterator.next();

            if (player.getDirham() <= 0) {
                player.setOver(true);
            }

            if (player.isOver()) {
                iterator.remove();
            }

        }


        refreshGameState();
        controller.drawPlayer(playerList, currPlayer);

        //If there is only one surviving player, the game is over.
        //如果存活玩家仅剩一位则游戏结束
        if (rotatePlayerList.size() <= 1) {
//            Player player = rotatePlayerList.get(0);
//            if (player.getRugCount()<=0) {
//                char winner = Marrakech.getWinner(gameState.toString());
            Integer rugCount = rotatePlayerList.get(0).getRugCount();
            if (rugCount<=0){
                controller.showAlert(Alert.AlertType.INFORMATION, "Tip:", "Game over"+rotatePlayerList.get(0).getName()+ "won!");
                controller.switchDiceBtn(true);
                controller.switchClickArea(true);
                controller.switchTurnBtn(true);
                return true;
            }

        }

        return false;


    }


    //Update Board String
    //更新板字符串
    private void refreshGameState() {

        assamStrings.setLength(0);
        assamStrings.append(assam.getAssamStr());

        playerStrings.setLength(0);
        for (Player player : playerList) {
            playerStrings.append(player.getPlayerStr());
        }

        boardStrings.setLength(0);
        boardStrings.append("B");
        for (Board[] boards : boardArray) {
            for (Board board : boards) {
                boardStrings.append(board.getBoardStr());
            }
        }

        rugStrings.setLength(0);
        for (Rug rug : rugList) {
            rugStrings.append(rug.getRugStr());
        }

        gameState.setLength(0);
        gameState.append(playerStrings).append(assamStrings).append(boardStrings);
    }

    /*
     * 属性返回
     * Return attributes
     * */
    public static Board[][] getBoardArray() {
        return boardArray;
    }

    public static StringBuilder getGameState() {
        return gameState;
    }

}