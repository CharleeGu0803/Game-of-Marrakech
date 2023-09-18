package comp1110.ass2.gui;

import comp1110.ass2.Assam;
import comp1110.ass2.Board;

import java.util.HashMap;

//游戏开始的主开关，后续备用
public class GameStart {
    public static Assam assam;
    private  String[][] a = new String[7][7];
    public static HashMap result = new HashMap();
    public static void main(String[] args) {
        Board board = new Board();

        HashMap<String ,String> map = new HashMap<>();
        String firstPoint = map.put(Board.getBoardString().substring(3,5), Board.getBoardString().substring(1,3));
        String secondPoint = map.put(Board.getBoardString().substring(6,7), Board.getBoardString().substring(1,3));


    }


}
