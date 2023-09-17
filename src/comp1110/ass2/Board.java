package comp1110.ass2;

import java.util.ArrayList;
import java.util.HashMap;

public class Board {
    private String gameString;
    private static String boardString;
    private boolean empty;
    private char squareColor;
    private Position posRug1;
    private Position posRug2;
    private String abbRug;
    private  String[][] square = new String[7][7];
    private String value;//value是取boardstring中方格的颜色
    private String key;//key是取boardstring中方格的坐标

    private HashMap<String, String> rug_result = new HashMap<>();//“坐标+颜色”的集合

    public String[][] BoardString(String gameString){//返回每个方块的相关数据的数组集合
        Gamestate gamestate = new Gamestate(gameString);
        this.boardString = gamestate.getBoardString();
        int h = 0;//因为i和j都必须小于7，而boardString中有49份数据，所以设置一个没有大小限制的整数h来取出数据
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                square[i][j] = boardString.substring(h,(h+3));//the array of square string
                value = square[i][j].substring(0,1);
                key = square[i][j].substring(1,3);
                rug_result.put(key,value);
                h++;
            }
        }
        return square;
    }

    public String[][] getSquare() {
        return square;
    }

    public void setSquare(String[][] square) {
        this.square = square;
    }

    public ArrayList<String> isEmpty() {//Check if the box is empty, return Yes if it is, return No if it is not
        ArrayList<String> isEmpty = new ArrayList<String>();
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (square[i][j].charAt(0) == 'n' && square[i][j].substring(1).equals("00")){
                    //如果方块中存储的数据第1个是‘n’， 2和3的字符串是”00“，则该方块一定为空
                    isEmpty.add("yes");
                }else{
                    isEmpty.add("no");
                }

            }
        }
        return isEmpty;
    }
    public String squareColors(String abbRug){
        char[] abbRugChar = abbRug.toCharArray();
        if(abbRugChar.length == 3){//check length at first
            if(abbRugChar[0] == 'c'){//check color of the rug
                return "cyan";
            }else if (abbRugChar[0] == 'y'){
                return "yellow";
            }else if (abbRugChar[0] == 'r') {
                return "red";
            }else if (abbRugChar[0] =='p') {
                return "purple";
            }else {
                System.out.println("There is an error in the data");
                return "null";
            }
        }else {
            System.out.println("There is an error in the data");
            return "";
        }
    }
    public String squareID(String abbRug){
        char[] abbRugChar = abbRug.toCharArray();
        if(abbRugChar.length == 3){
            return String.valueOf(abbRugChar[1]+abbRugChar[2]);
        }else {
            System.out.println("There is an error in the data");
            return "";
        }
    }

    public static String getBoardString() {
        return boardString;
    }


    //    public Position[] occupyPos(String abbRug){
//        if(abbRug.equals())
//
//        }
//
//
}
