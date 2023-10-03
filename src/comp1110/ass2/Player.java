package comp1110.ass2;

import comp1110.ass2.gittest.C;
import comp1110.ass2.util.Constants;

import java.util.ArrayList;
import java.util.HashMap;

public class Player {
    private String name;//姓名
    private char playColor;
    private int dirham;
    private int leftRug;
    private boolean isInGame;
    private String gameString;
    private String playerString;
    private int playerNum;
    private String[] spPlayers;
    private  boolean isOver ;//是否已经结束游戏


    public Player() {
    }

    public Player(String gameString){
        Gamestate gamestate = new Gamestate(gameString);
        this.playerString = gamestate.getPlayerString();

        this.spPlayers = playerString.split("P");//the array of players string
        this.playerNum = spPlayers.length - 1;//length minus 1 because of the first string is""
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public char getPlayColor() {
        return playColor;
    }

    public void setPlayColor(char playColor) {
        this.playColor = playColor;
    }

    public int getDirham() {
        return dirham;
    }

    public void setDirhams(int dirham) {
        this.dirham = dirham;
    }

    public int getLeftRug() {
        return leftRug;
    }

    public void setLeftRug(int leftRug) {
        this.leftRug = leftRug;
    }

    public boolean isInGame() {
        return isInGame;
    }

    public void setInGame(boolean inGame) {
        isInGame = inGame;
    }

    public int getPlayerNum() {
        return playerNum;
    }

    public void setPlayerNum(int playerNum) {
        this.playerNum = playerNum;
    }

    public String getGameString() {
        return gameString;
    }

    public void setGameString(String gameString) {
        this.gameString = gameString;
    }

    public String getPlayerString() {
        return playerString;
    }

    public void setPlayerString(String playerString) {
        this.playerString = playerString;
    }

    public ArrayList<Character> playColors(){//Returns the color chosen by the player
        ArrayList <Character> playColors = new ArrayList<Character>();
        for (int i = 1; i <spPlayers.length ; i++) {//the first string is"",so i starts from 1
            String strP = spPlayers[i];
            playColors.add(strP.charAt(0));
        }
        return playColors;
    }

    public ArrayList<Integer> playDirhams(){//Returns the number of dirhams owned by the player
        ArrayList<Integer> playDirhams = new ArrayList<Integer>();
        for (int i = 1; i <spPlayers.length ; i++) {//the first string is"",so i starts from 1
            String strP = spPlayers[i];
            playDirhams.add(Integer.parseInt(strP.substring(1, 2)) * 100+Integer.parseInt(strP.substring(2, 3))*10 + Integer.parseInt(strP.substring(3, 4)));
        }
        //循环好像有点疑问
        return playDirhams;
    }
    public ArrayList<Integer> playRugs(){//Returns the number of rugs the player has left
        ArrayList<Integer> playRugs = new ArrayList<Integer>();
        for (int i = 1; i <spPlayers.length ; i++) {//the first string is"",so i starts from 1
            String strP = spPlayers[i];
            playRugs.add(Integer.parseInt(strP.substring(4, 5))*10 + Integer.parseInt(strP.substring(5, 6)));
        }
        return playRugs;
    }


    public ArrayList<String> playInGames(){//Returns whether the player is in the game
        ArrayList<String> playInGames = new ArrayList<String>();
        for (int i = 1; i <spPlayers.length ; i++) {//the first string is"",so i starts from 1
            String strP = spPlayers[i];
            if (strP.charAt(6) == 'i'){
                playInGames.add("in");
            } else if (strP.charAt(6) == 'o') {
                playInGames.add("out");
            }else {
                throw new IllegalArgumentException("There is an error in the data");
            }
        }
        return playInGames;
    }
    public HashMap<String,Integer> getWinnerCouple() {
        HashMap<String, Integer> color_map = new HashMap<>();
        for (int i = 1; i < spPlayers.length; i++) {
            if (spPlayers[i].charAt(spPlayers[i].length() - 1)=='i') {//最后一个字符串是i
                String key = String.valueOf(spPlayers[i].charAt(0));   // 提取第二个字符作为 key
                int value = Integer.parseInt(spPlayers[i].substring(2, 5));
                color_map.put(key, value);
            }
        }
        return color_map;
    }
    public HashMap<String,String> getWhetherExist() {
        HashMap<String, String> exist_map = new HashMap<>();
        for (int i = 1; i < spPlayers.length; i++) {
            String key = String.valueOf(spPlayers[i].charAt(0));   // 提取第二个字符作为 key
            String value = String.valueOf(spPlayers[i].charAt(spPlayers[i].length() - 1));
            exist_map.put(key, value);
        }
        return exist_map;
    }

    public void setOver(boolean over) {
        isOver = over;
    }
    public boolean isOver() {
        return isOver;
    }
}

