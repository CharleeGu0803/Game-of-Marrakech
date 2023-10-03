package comp1110.ass2;

import java.util.ArrayList;
import java.util.HashMap;

public class Board {
    private String gameString;
    private static String boardString;
    private Position posRug1;
    private Position posRug2;
    private  String[][] square = new String[7][7];
    private String value;//value是取boardstring中方格的颜色
    private String key;//key是取boardstring中方格的坐标
    public boolean[][] isEmpty = new boolean[7][7];//二维数组存储是否被覆盖
    char[][] rugColor = new char[7][7];//二维数组存储是否被覆盖颜色
    int[][] rugID = new int[7][7];//二维数组存储rug的ID
    int[][][] rugsCoordinates = new int[7][7][4];//三维数组，前两个分别表示x轴和y轴，最后一组存储四个int，代表rug的x1,y1,x2,y2
    Position[] rugPosition = new Position[2];//储存地毯的位置

    private HashMap<String, String> rug_result = new HashMap<>();//“坐标+颜色”的集合
    static  ArrayList<String> valuesList = new ArrayList<>(); // 创建一个用于存储颜色值的ArrayList

    public String[][] squareString(String gameString){//返回每个方块的相关数据的数组集合
        Gamestate gamestate = new Gamestate(gameString);
        this.boardString = gamestate.getBoardString();
        int h = 0;//因为i和j都必须小于7，而boardString中有49份数据，所以设置一个没有大小限制的整数h来取出数据
        valuesList.clear();  // 清空valuesList，为新的gameString做
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                square[i][j] = boardString.substring(h, (h+3)); // 为方块数组赋值
                value = square[i][j].substring(0,1); // 获取颜色值
                key = square[i][j].substring(1,3); // 获取坐标/ID
                valuesList.add(value); // 将所有的颜色值添加到ArrayList中
                rug_result.put(key, value);
                h += 3; // 你可能想要将h增加3，因为boardString中的每个信息都是3个字符长
            }
        }
        return square;
    }
    public ArrayList<String> colorString(String gameString) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                valuesList.add(value); // 将所有的颜色值添加到ArrayList中
            }
        }
        return valuesList;
    }



    public String[][] getSquare() {
        return square;
    }
    public ArrayList<String> getValuesList() {
        return valuesList;
    }


    public void setSquare(String[][] square) {
        this.square = square;
    }

    public boolean[][] isEmpty() {//Check if the box is empty, return true if it is, return false if it is not
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (square[i][j].equals("n00")){
                    //如果方块中存储的数据是”n00“，则该方块一定为空
                    isEmpty[i][j] = true;
                }else{
                    isEmpty[i][j] = false;
                }
            }
        }
        return isEmpty;
    }
    public char[][] squareColors(){
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {//获取每个坐标的颜色，存入‘c’‘y’‘r’‘p’字符，如果没有颜色，则字符为‘n’
                rugColor[i][j] = square[i][j].charAt(0);
            }
        }
        return rugColor;
    }

    public int[][] squareIDs(){
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {//获取每个坐标的毯子ID，存入‘c’‘y’‘r’‘p’字符，如果没有颜色，则字符为‘n’
                if(square[i][j].equals("n00")){//当方格为空时，字符串为n00，而rugID存在为00的情况（第一块毯子），所以需要先判断是否为空
                    rugID[i][j] = -1;//如果为空，传入-1
                }else {
                    rugID[i][j] = Integer.parseInt(square[i][j].substring(1, 3));//如果不为空，提取ID字符串并转换为int
                }
            }
        }
        return rugID;
    }
    public int[][][] squareCoordinates(){
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if(square[i][j].equals("n00")){
                    //First determine whether the square is empty, if so, all coordinates are assigned -1.
                    rugsCoordinates [i][j][0] = -1;
                    rugsCoordinates [i][j][1] = -1;
                    rugsCoordinates [i][j][2] = -1;
                    rugsCoordinates [i][j][3] = -1;
                }else{
                    //If the square is not empty, the coordinates of the square are part of the blanket, return its coordinates as x1,y1.
                    rugsCoordinates [i][j][0] = i;
                    rugsCoordinates [i][j][1] = j;
                    for (int k = 0; k < 7; k++) {
                        for (int l = 0; l < 7; l++) {
                            // Traverse the board, find a square with different coordinates but the same color and rugID, and return the coordinates of that square as x2,y2.
                            if((i!=k||j!=l)&&rugColor[k][l]==rugColor[i][j]&&rugID[k][l] == rugID[i][j]){
                                rugsCoordinates [i][j][2] = k;
                                rugsCoordinates [i][j][3] = l;
                            }
                        }

                        }
                }
            }
        }
        return rugsCoordinates;
    }
    public static String getBoardString() {
        return boardString;
    }
}
