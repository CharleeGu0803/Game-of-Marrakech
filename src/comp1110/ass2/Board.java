package comp1110.ass2;

import java.util.ArrayList;

public class Board {
    private String gameString;
    private static String boardString;
    private boolean empty;
    private char squareColor;
    private Position posRug1;
    private Position posRug2;
    private String abbRug;
    private final String[] square = new String[49]  ;

    public String[] BoardString(String gameString){//返回每个方块的相关数据的数组集合
        Gamestate gamestate = new Gamestate(gameString);
        this.boardString = gamestate.getPlayerString();
        for (int i = 0; i < (boardString.length()/3); i++) {
            square[i] = boardString.substring(i,(i+3));//the array of square string
        }
        return this.square;
    }
    public ArrayList<String> isEmpty() {//Check if the box is empty, return Yes if it is, return No if it is not
        ArrayList<String> isEmpty = new ArrayList<String>();
        for (int i = 0; i < square.length; i++) {
            if (square[i].charAt(0) == 'n' && square[i].substring(1).equals("00")){
                isEmpty.add("yes");
            }else{
                isEmpty.add("no");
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
