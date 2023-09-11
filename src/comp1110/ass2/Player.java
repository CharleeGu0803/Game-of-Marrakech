package comp1110.ass2;

import comp1110.ass2.gittest.C;

import java.util.ArrayList;

public class Player {
    private String name;//姓名
    private int id;//玩家id——1、2、3、4
    private char playColor;
    private int dirhams;
    private int num_Rug;
    private boolean isInGame;
    private String gameString;
    private String playerString;
    private int playerNum;
    private String[] spPlayers;

    public Player(String name, int id, char playColor, int dirhams, int num_Rug, boolean isInGame) {
        this.name = name;
        this.id = id;
        this.playColor = playColor;
        this.dirhams = dirhams;
        this.num_Rug = num_Rug;
        this.isInGame = isInGame;
    }
    public Player(String gameString){
        this.gameString = gameString;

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

    public int getDirhams() {
        return dirhams;
    }

    public void setDirhams(int dirhams) {
        this.dirhams = dirhams;
    }

    public int getNum_Rug() {
        return num_Rug;
    }

    public void setNum_Rug(int num_Rug) {
        this.num_Rug = num_Rug;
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
//    Select the colors, the use of which players.
    public ArrayList<Character> checkColor(){
        ArrayList <Character> exColor = new ArrayList<Character>();
        for (int i = 1; i <spPlayers.length ; i++) {//the first string is"",so i starts from 1
            String strP = spPlayers[i];
//            if (strP.charAt(6)== 'i'){
            exColor.add(strP.charAt(0));
        }
        return exColor;

    }
//    public Player[] CrePlayers(){
//        Player[] players = new Player[playerNum];//create an array of players
//        for (int i = 1; i <spPlayers.length ; i++) {//the first string is"",so i starts from 1
//            String strP = spPlayers[i];
//            players[i-1].playColor = strP.charAt(0);
//            players[i-1].dirhams= Integer.parseInt(strP.substring(1, 2)) * 100+Integer.parseInt(strP.substring(2, 3))*10 + Integer.parseInt(strP.substring(2, 3));
//            players[i-1].num_Rug= Integer.parseInt(strP.substring(4, 5))*10 + Integer.parseInt(strP.substring(5, 6));
//            players[i-1].isInGame = (strP.substring(6).equals("i"));}
//        return players;
//    }
    public void move() {
        //判断是否到边缘
        //判断得分情况
    }

}
