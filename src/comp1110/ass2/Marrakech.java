package comp1110.ass2;
/*
*@author1: Jiaxin Xiao
*@author2: Jing Gu
*/
import comp1110.ass2.discard.Board;
import comp1110.ass2.discard.Player;
import comp1110.ass2.util.BoardUtil;
import comp1110.ass2.util.StringUtil;

import java.util.*;

public class Marrakech {

    /**
     * Determine whether a rug String is valid.
     * For this method, you need to determine whether the rug String is valid, but do not need to determine whether it
     * can be placed on the board (you will determine that in Task 10 ). A rug is valid if and only if all the following
     * conditions apply:
     * - The String is 7 characters long
     * - The first character in the String corresponds to the colour character of a Player present in the game
     * - The next two characters represent a 2-digit ID number
     * - The next 4 characters represent coordinates that are on the board
     * - The combination of that ID number and colour is unique
     * To clarify this last point, if a rug has the same ID as a rug on the board, but a different colour to that rug,
     * then it may still be valid. Obviously multiple rugs are allowed to have the same colour as well so long as they
     * do not share an ID. So, if we already have the rug c013343 on the board, then we can have the following rugs
     * - c023343 (Shares the colour but not the ID)
     * - y013343 (Shares the ID but not the colour)
     * But you cannot have c014445, because this has the same colour and ID as a rug on the board already.
     *
     * @param gameString A String representing the current state of the game as per the README
     * @param rug        A String representing the rug you are checking
     * @return true if the rug is valid, and false otherwise.
     */
    public static boolean isRugValid(String gameString, String rug) {
        List<String> boardStrList = StringUtil.splitBoardStrings(gameString);
        List<String> playerStrList = StringUtil.splitPlayerStrings(gameString);
        Object[] rugInfo = StringUtil.splitRugStrings(rug);


        ArrayList<Character> playColors = new ArrayList<>();
        for (int i = 0; i < playerStrList.size(); i++) {
            String player = playerStrList.get(i);
            playColors.add(player.charAt(1));
        }//get the color which is using

        boolean rugOnBoard = false;
        if ((int) rugInfo[1] < 7 && (int) rugInfo[1] >= 0
                && (int) rugInfo[2] < 7 && (int) rugInfo[2] >= 0
                && (int) rugInfo[3] < 7 && (int) rugInfo[3] >= 0
                && (int) rugInfo[4] < 7 && (int) rugInfo[4] >= 0) {
            rugOnBoard = true;
        } //check if rug on the board or not

        if (rug.length() != 7) {
            return false;
        }
        //the rugColor corresponds to the colour character of a Player present in the game
        else if (!playColors.contains(rugInfo[0])) {
            return false;
        }
        //the rugID must be a positive number
        else if ((int) rugInfo[5] < 0) {
            return false;
        } else if (!rugOnBoard) {
            return false;
        } else if (boardStrList.contains(rugInfo[6])) {
            return false;
        } else {
            return true;
        }
    }

    //FIXME: Task 4

    /**
     * Roll the special Marrakech die and return the result.
     * Note that the die in Marrakech is not a regular 6-sided die, since there
     * are no faces that show 5 or 6, and instead 2 faces that show 2 and 3. That
     * is, of the 6 faces
     * - One shows 1
     * - Two show 2
     * - Two show 3
     * - One shows 4
     * As such, in order to get full marks for this task, you will need to implement
     * a die where the distribution of results from 1 to 4 is not even, with a 2 or 3
     * being twice as likely to be returned as a 1 or 4.
     *
     * @return The result of the roll of the die meeting the criteria above
     */
    public static int rollDie() {
        int[] numbers = {1, 2, 3, 4};
        int[] weights = {1, 2, 2, 1};

        List<Integer> weightedList = new ArrayList<>();
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < weights[i]; j++) {
                weightedList.add(numbers[i]);
            }
        }

        Random rand = new Random();
        int randomIndex = rand.nextInt(weightedList.size());
        int randomValue = weightedList.get(randomIndex);//****佳欣修改
        return randomValue;

    }

    /**
     * Determine whether a game of Marrakech is over
     * Recall from the README that a game of Marrakech is over if a Player is about to enter the rotation phase of their
     * turn, but no longer has any rugs. Note that we do not encode in the game state String whose turn it is, so you
     * will have to think about how to use the information we do encode to determine whether a game is over or not.
     *
     * @param currentGame A String representation of the current state of the game.
     * @return true if the game is over, or false othe
     * rwise.
     */

    public static boolean isGameOver(String currentGame) {
        // FIXME: Task 8
        Player player = new Player(currentGame);
        List<String> gameStatuses_exit = player.playInGames();
        List<Integer> gameStatuses_rug = player.playRugs();
        int count = 0;
        int count2 = 0;
        //if there's less than one people remaining in the game , the game is over
        for (int i = 0; i < gameStatuses_exit.size(); i++) {
            if ("in".equals(gameStatuses_exit.get(i))) {
                count++;
                if (gameStatuses_rug.get(i) == 0) {
                    count2++;
                }
            }
        }
        if (count == 0 || count2 == count) {
            return true;
        }
        return false;
    }

    /**
     * Implement Assam's rotation.
     * Recall that Assam ne -- he cannot be rotated a full 180 degrees.
     * For example, if he is currently facing North (towards the top of the board), then he could be rotated to face
     * East or West, but not South. Assam can also only be rotated in 90 degree increments.
     * If the requested rotation is illegal, you should return Assam's current state unchanged.
     *
     * @param currentAssam A String representing Assam's current state
     * @param rotation     The requested rotation, in degrees. This degree reading is relative to the direction Assam
     *                     is currently facing, so a value of 0 for this argument will keep Assam facing in his
     *                     current orientation, 90 would be turning him to the right, etc.
     * @return A String representing Assam's state after the rotation, or the input currentAssam if the requested
     * rotation is illegal.may only be rotated left or right, or left alo
     */
    public static String rotateAssam(String currentAssam, int rotation) {

        StringBuilder sb = new StringBuilder(currentAssam);

        char c = sb.charAt(3);//Original Direction Acquisition原方向获取

        if (rotation % 90 != 0) {
            return currentAssam;
        }

            switch (rotation/90 ) {
                case 0:
                    sb.setCharAt(3, c);
                    break;
                case 3://270 degrees is a counterclockwise rotation 270度是逆时针旋转
                    switch (c) {
                        case 'E':
                            sb.setCharAt(3, 'N');
                            break;
                        case 'S':
                            sb.setCharAt(3, 'E');
                            break;
                        case 'W':
                            sb.setCharAt(3, 'S');
                            break;
                        case 'N':
                            sb.setCharAt(3, 'W');
                            break;
                    }
                    break;

                case 1://90 degrees is a clockwise rotation 90度是顺时针旋转
                    switch (c) {
                        case 'E':
                            sb.setCharAt(3, 'S');
                            break;
                        case 'S':
                            sb.setCharAt(3, 'W');
                            break;
                        case 'W':
                            sb.setCharAt(3, 'N');
                            break;
                        case 'N':
                            sb.setCharAt(3, 'E');
                            break;
                    }}

        return sb.toString();
    }

    /**
     * Determine whether a potential new placement is valid (i.e that it describes a legal way to place a rug).
     * There are a number of rules which apply to potential new placements, which are detailed in the README but to
     * reiterate here:
     * 1. A new rug must have one edge adjacent to Assam (not counting diagonals)
     * 2. A new rug must not completely cover another rug. It is legal to partially cover an already placed rug, but
     * the new rug must not cover the entirety of another rug that's already on the board.
     *
     * @param gameState A game string representing the current state of the game
     * @param rug       A rug string representing the candidate rug which you must check the validity of.
     * @return true if the placement is valid, and false otherwise.
     */
    public static boolean isPlacementValid(String gameState, String rug) {
        //Board Character Intercept板字符截取
        List<String> boardStrings = StringUtil.splitBoardStrings(gameState);
        //Used to store non-empty board strings, used later to determine whether the carpet is placed legally
        // 用于存放非空的板字符串,用作之后判断地毯放置是否合法
        List<String> borderStr = new ArrayList<>();
        //Carpet Location Coordinate Intercept
        //地毯位置坐标截取
        String rugPosition = rug.substring(3, 7);    //y085455
        String rug1Position = rug.substring(3, 5);    //y085455
        //地毯第二个格子的位置
        String rug2PutPosition = rug.substring(5, 7);
        //Determine if the board does not have a color, if it does, store the color and the coordinates of the board in the set.
        // 判断板是否不存在颜色,如存在则将颜色和该板所在坐标存入集合
        for (int i = 0; i < boardStrings.size(); i++) { //在boardsize中遍历
            if (boardStrings.get(i).charAt(0) != 'n') {
                int x;
                int y;
                x = i / 7;
                if (x == 0) {
                    y = i;
                } else {
                    y = i - (x * 7);
                }
                borderStr.add(boardStrings.get(i) + x + "" + y + "");
            }
        }
        //By obtaining a collection of rugs with complete surfaces (i.e., two palaces are shown).
        //通过获取表面完整（即显示了两个宫格）的地毯集合。
        List<String> surfaceRug = BoardUtil.getSurfaceRug(borderStr);
        //1, determine whether the carpet is completely covered with other carpet
        //1、判断地毯是否完全覆盖其他地毯
        for (String s : surfaceRug) {
            if (rug1Position.equals(s.substring(3, 5)) && rug2PutPosition.equals(s.substring(5,7))) {
                return false;
            }
            else if (rug2PutPosition.equals(s.substring(3, 5)) && rug1Position.equals(s.substring(5,7))) {
                return false;
            }
        }
        //Carpet header row and column coordinates
        // 地毯头部行列坐标
        int beginRow = Integer.parseInt(rugPosition.substring(0, 1));
        int beginCol = Integer.parseInt(rugPosition.substring(1, 2));
        //Carpet Tail Row Coordinates
        // 地毯尾部行列坐标
        int endRow = Integer.parseInt(rugPosition.substring(2, 3));
        int endCol = Integer.parseInt(rugPosition.substring(3, 4));
        //Get current Assam coordinates
        // 获取当前阿萨姆坐标
        int asmIndex = gameState.indexOf("A");
        int row = Integer.parseInt(gameState.substring(asmIndex + 1, asmIndex + 2));
        int col = Integer.parseInt(gameState.substring(asmIndex + 2, asmIndex + 3));
        //Carpet headrest judgement
        // 地毯头部贴靠判断
        if ((beginRow != row || beginCol != col) && (endRow != row || endCol != col)) {
            if (beginRow + 1 == row && beginCol == col) {
                return true;
            }
            if (beginRow - 1 == row && beginCol == col) {
                return true;
            }
            if (beginRow == row && beginCol + 1 == col) {
                return true;
            }
            if (beginRow == row && beginCol - 1 == col) {
                return true;
            }
            //Carpet Tailgate Judgement
            // 地毯尾部贴靠判断
            if (endRow + 1 == row && endCol == col) {
                return true;
            }
            if (endRow - 1 == row && endCol == col) {
                return true;
            }
            if (endRow == row && endCol + 1 == col) {
                return true;
            }
            if (endRow == row && endCol - 1 == col) {
                return true;
            }
        }
        return false;
    }

    /**
     * Determine the amount of payment required should another Player land on a square.
     * For this method, you may assume that Assam has just landed on the square he is currently placed on, and that
     * the Player who last moved Assam is not the Player who owns the rug landed on (if there is a rug on his current
     * square). Recall that the payment owed to the owner of the rug is equal to the number of connected squares showing
     * on the board that are of that colour. Similarly to the placement rules, two squares are only connected if they
     * share an entire edge -- diagonals do not count.
     *
     * @param gameString A String representation of the current state of the game.
     * @return The amount of payment due, as an integer.
     */
    public static int getPaymentAmount(String gameString) {
        //Get current Assam coordinates
        // 获取当前阿萨姆坐标
        int asmIndex = gameString.indexOf("A");
        int row = Integer.parseInt(gameString.substring(asmIndex + 1, asmIndex + 2));
        int col = Integer.parseInt(gameString.substring(asmIndex + 2, asmIndex + 3));
        //Get the set of board characters
        //获取板字符集合
        List<String> boardStrings = StringUtil.splitBoardStrings(gameString);
        String[][] boarAry = new String[7][7];
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                int num = i * 7 + j;
                boarAry[i][j] = boardStrings.get(i * 7 + j).substring(0,1);;
            }
        }
        String colorID = boarAry[row][col];
        if (!colorID.equals("n")) {
            return BoardUtil.countConnectedElements(boarAry, row, col, colorID);
        }
        return -1;
    }

    /**
     * Determine the winner of a game of Marrakech.
     * For this task, you will be provided with a game state string and have to
     * 1. return a char representing the colour of the winner of the game.
     * （So for example if the cyan Player is the winner, then you return 'c', if the red Player is the winner return 'r', etc...
     * 2. If the game is not yet over, then you should return 'n'.
     * 3. If the game is over, but is a tie, then you should return 't'.
     * 4. a Player's total score = their number of dirhams + the number of squares showing on the board that are of their colour,
     * 5.  a Player who is out of the game cannot win.
     * 6.  If multiple players have the same total score, the Player with the largest number of dirhams wins.
     * If multiple players have the same total score and number of dirhams, then the game is a tie.
     * <p>
     * 先比较总分，如果总分一样，比较 dirhams ,如果 dirhams一样 "t"
     *
     * @param gameState A String representation of the current state of the game
     * @return A char representing the winner of the game as described above.
     */
    public static char getWinner(String gameState) {
        Board board = new Board();
        board.squareString(gameState);
        ArrayList<String> list = board.getValuesList(); //The big paragraph after BB后面的那一大段

        Player player = new Player(gameState);
        HashMap<String, String> existMap = player.getWhetherExist(); //Is the player still on the field玩家是否还在场内
        HashMap<String, Integer> dirhamsMap = player.getWinnerCouple(); //Number of dims per player每个玩家的dim数量

        Map<String, Integer> carpetCount = new HashMap<>();
        carpetCount.put("c", 0);
        carpetCount.put("y", 0);
        carpetCount.put("p", 0);
        carpetCount.put("r", 0);
        for (String ch : list) {
            if (carpetCount.containsKey(ch)) {
                carpetCount.put(ch, carpetCount.get(ch) + 1);
            }
        }//Number of blankets left on the field and player color
        // 场上剩下的毯子数量和玩家颜色

        if (!isGameOver(gameState)) {
            return 'n';
        }

        String maxKey = null;
        int maxScore = -1;
        int maxDirhams = -1;
        boolean isTie = false;

        for (String key : existMap.keySet()) {
            if ("i".equals(existMap.get(key))) {
                int playerDirhams = dirhamsMap.getOrDefault(key, 0);
                int playerCarpetCount = carpetCount.getOrDefault(key, 0);
                int totalScore = playerDirhams + playerCarpetCount;

                if (totalScore > maxScore || (totalScore == maxScore && playerDirhams > maxDirhams)) {
                    maxScore = totalScore;
                    maxDirhams = playerDirhams;
                    maxKey = key;
                    isTie = false;
                } else if (totalScore == maxScore && playerDirhams == maxDirhams) {
                    isTie = true;
                }
            }
        }
        if (isTie) {
            return 't';
        }
        return maxKey.charAt(0);
    }

    /**
     * Implement Assam's movement.
     * Assam moves a number of squares equal to the die result, provided to you by the argument dieResult. Assam moves
     * in the direction he is currently facing. If part of Assam's movement results in him leaving the board, he moves
     * according to the tracks diagrammed in the assignment README, which should be studied carefully before attempting
     * this task. For this task, you are not required to do any checking that the die result is sensible, nor whether
     * the current Assam string is sensible either -- you may assume that both of these are valid.
     *
     * @param currentAssam A string representation of Assam's current state.
     * @param dieResult    The result of the die, which determines the number of squares Assam will move.
     * @return A String representing Assam's state after the movement.
     */
    public static String moveAssam(String currentAssam, int dieResult) {
        int aryRow = Integer.parseInt(currentAssam.substring(1, 2));//横坐标
        int aryCol = Integer.parseInt(currentAssam.substring(2, 3));//纵坐标
        String direction = currentAssam.substring(3, 4);

        int spillNum; // amount of movement after spilling over the board edge

        switch (direction) {
            case "N":
                if (aryCol - dieResult < 0) {//Need to turn需要转向
                    spillNum = dieResult - aryRow;
                    direction = (aryRow % 2 == 0) ? (aryRow == 6 ? "W" : "S") : "S";//这里是判断方向--已经修改
//                    aryCol += (aryCol % 2 == 0 ||aryCol != 6) ? ( -(spillNum+1) ) :  -(spillNum+1) ;
                    if (aryRow % 2 == 0 && aryRow != 6) {
                        aryCol = dieResult-aryCol-1;
                        aryRow += 1;
                        //// if even and not equal to 6 row+1 longitudinal becomes -spillNUm
                        //如果是偶数且不等于6 row+1 纵变成-spillNUm
                    } else if (aryRow % 2 != 0) {
                        aryCol = dieResult-aryCol-1;
                        aryRow -=1;
                        //If odd, row-1 becomes -spillNum.
                        //如果是奇数 row-1 纵变成 -spillNum
                    } else if (aryRow == 6){
                        aryRow = 7-dieResult+aryCol;
                        aryCol = 0;
                    }
                   //纵坐标
                    //如果是偶数且不等于6 row+1 纵变成-spillNUm
                    //如果是基数 row-1 纵变成 -spillNum


                } else {
                    aryCol -= dieResult;
                    //There is no transgression if it is less than
                    //小于的话没有越界问题
                }
                break;
            case "W":
                if (aryRow - dieResult < 0) {
                    spillNum = dieResult - aryRow;
                    direction = (aryCol % 2 == 0) ? (aryCol == 6 ? "N" : "E") : "E";
                    if (aryCol % 2 == 0 && aryCol != 6) {
                        aryRow = spillNum-1;
                        aryCol += 1;    //If even and not equal to 6 row+1 longitudinal becomes -spillNUm
                        // 如果是偶数且不等于6 row+1 纵变成-spillNUm
                    } else if (aryCol % 2 != 0) {
                        aryRow = spillNum-1;
                        aryCol -= 1;   //If odd, row-1 becomes -spillNum.
                        // 如果是奇数 row-1 纵变成 -spillNum
                    } else {
                        aryRow = 0;
                        aryCol = 7-spillNum;
                    }
                } else {
                    aryRow -= dieResult;
                }
                break;
            //if base row+1 row+1 column becomes ()
            //If the number is even and not equal to 0, row-1 becomes
            //If the number is even and equal to 0, count separately.
            //如果是基数 row+1 纵变成（）
            //如果是偶数且不等于0 row-1 纵变成
            //如果是偶数等于0 另外算
            case "S":
                if (aryCol + dieResult > 6) {
//                    spillNum = dieResult - (6 - aryRow);
                    direction = (aryRow % 2 == 0) ? (aryRow == 0 ? "E" : "N") : "N";//Direction of Judgment方向判断
                    if (aryRow % 2 == 0 && aryRow != 0) {
                        aryRow -=1 ;
                        aryCol =13-aryCol-dieResult;
                    } else if (aryRow % 2 != 0) {
                        aryRow += 1 ;
                        aryCol =13-aryCol-dieResult;
                    } else {
                        aryRow =  aryCol + dieResult -7;
                        aryCol = 6;

                    }
                } else {
                    aryCol += dieResult;
                }
                break;


            case "E":
                if (aryRow + dieResult > 6) {
//                    spillNum = dieResult - (6 - aryCol);
                    direction = (aryCol % 2 == 0) ? (aryCol == 0 ? "S" : "W") : "W";
                    if (aryCol ==2 || aryCol==4 ||aryCol==6) {//2,4,6
                        aryCol -=1 ; //y + 1
                        aryRow =13-aryRow-dieResult; //x
                    } else if (aryCol ==1 || aryCol==3 || aryCol==5) { //1,3,5
                        aryCol += 1 ;
                        aryRow =13-aryRow-dieResult;
                    } else if(aryCol == 0){ //0
                        aryCol =aryRow + dieResult -7;
                        aryRow =6;
                    }
                } else {
                    aryRow += dieResult;
                }
                break;
        }
        return "A" + aryRow + aryCol + direction;

    }


    /**
     * Place a rug on the board
     * This method can be assumed to be called after Assam has been rotated and moved, i.e in the placement phase of
     * a turn. A rug may only be placed if it meets the conditions listed in the isPlacementValid task. If the rug
     * placement is valid, then you should return a new game string representing the board after the placement has
     * been completed. If the placement is invalid, then you should return the existing game unchanged.
     *
     * @param currentGame A String representation of the current state of the game.
     * @param rug         A String representation of the rug that is to be placed.
     * @return A new game string representing the game following the successful placement of this rug if it is valid,
     * or the input currentGame unchanged otherwise.
     */
    public static String makePlacement(String currentGame, String rug) {

   // FIXME: Task 14
   //if the placement is invalid, return the existing game unchanged.
        if (!isPlacementValid(currentGame, rug)) {
            return currentGame;
        }

        int rugX1=Integer.parseInt(rug.substring(3,4));
        int rugY1=Integer.parseInt(rug.substring(4,5));
        int rugX2=Integer.parseInt(rug.substring(5,6));
        int rugY2=Integer.parseInt(rug.substring(6)); //now we have x1,y1,x2,y2 of the rug

    //if 2 squares of rug aren't connected, invalid
        if (!((  (rugY1==rugY2+1 || rugY1==rugY2-1)&& rugX1==rugX2)||
                ( (rugX1==rugX2+1 || rugX1==rugX2-1))&& rugY1==rugY2)){
            return currentGame;
        }


        String subStringRug=rug.substring(0,3);
        int index1=currentGame.indexOf('B'); //find B where boardString starts
        for (int i=index1+1;i<index1+148;i=i+3){
            String ss = currentGame.substring(i,i+3);
            if (subStringRug.equals(ss)) {
                return currentGame;
            }
        }

        char rugColor=rug.charAt(0); //得到毯子颜色get rug color
        int indexPlayer=currentGame.indexOf(rugColor);

        String rugRemaining=currentGame.substring(indexPlayer+4,indexPlayer+6); //locate rug remaining in player string
        int rugR=Integer.parseInt(rugRemaining); //change it to int
        rugR=rugR-1;
        String newNumberString = String.format("%02d", rugR); //change it back to string

        StringBuilder new_Game= new StringBuilder(currentGame);
        new_Game.replace(indexPlayer+4,indexPlayer+6,newNumberString); //replace the old number(string) to new


        String rugID=rug.substring(1,3); //now we have rugID, we should replace something in boardString
        String rugReplace=rugColor+rugID;
        int indexBoard=currentGame.indexOf('B'); //locate boardString


        int boardIndex1=indexBoard+(rugX1*7+rugY1)*3+1; //index to find where to replace in boardString
        int boardIndex2=indexBoard+(rugX2*7+rugY2)*3+1;

        new_Game=new_Game.replace(boardIndex1,boardIndex1+3,rugReplace);
        new_Game=new_Game.replace(boardIndex2,boardIndex2+3,rugReplace);

        String newGameString=new_Game.toString();

        return newGameString;
    }

}
