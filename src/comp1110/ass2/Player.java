package comp1110.ass2;

import comp1110.ass2.gittest.C;

import java.util.ArrayList;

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
        ArrayList<String> playInGames = new ArrayList<>();
        for (int i = 1; i < spPlayers.length; i++) {
            String strP = spPlayers[i];
            try {
                if (strP.charAt(6) == 'i') {
                    playInGames.add("in");
                } else if (strP.charAt(6) == 'o') {
                    playInGames.add("out");
                } else {
                    throw new IllegalArgumentException("There is an error in the data");
                }
            } catch (IllegalArgumentException e) {
                System.err.println(e.getMessage());
                playInGames.add("error");
            }
        }
        return playInGames;
    }}
//        ArrayList<String> playInGames = new ArrayList<String>();
//        for (int i = 1; i <spPlayers.length ; i++) {//the first string is"",so i starts from 1
//            String strP = spPlayers[i];
//            if (strP.charAt(6) == 'i'){
//                playInGames.add("in");
//            } else if (strP.charAt(6) == 'o') {
//                playInGames.add("out");
//            }else {
////                System.out.println("There is an error in the data");
//                throw new IllegalArgumentException("There is an error in the data");
////                playInGames.add("x");
//            }
//        }
//        return playInGames;
//    }
