package comp1110.ass2.gui;

import comp1110.ass2.Assam;
import comp1110.ass2.Board;

import java.util.HashMap;

public class GameStart {
    public static Assam assam;
    public static HashMap result = new HashMap();
    public static void main(String[] args) {
        HashMap<String ,String> map = new HashMap<>();
        String firstPoint = map.put(Board.getBoardString().substring(3,5), Board.getBoardString().substring(1,3));
        String secondPoint = map.put(Board.getBoardString().substring(6,7), Board.getBoardString().substring(1,3));
    }
}
