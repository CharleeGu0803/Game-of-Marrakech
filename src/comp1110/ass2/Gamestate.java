package comp1110.ass2;

public class Gamestate {
    private String gameString;
    private String playerString;
    private String assamString;
    private String boardString;

    public Gamestate(String gameString) {
        this.gameString = gameString;

        //Split the gameString into three parts
        String[] sp1 = getGameString().split("A");
        this.playerString = sp1[0];//player string
        String spRight = sp1[1];

        String[] sp2 = spRight.split("B");
        this.assamString = sp2[0];//Assam string without the first character 'A'
        this.boardString = sp2[1];//Board string without the first character 'B'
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

    public String getAssamString() {
        return assamString;
    }

    public void setAssamString(String assamString) {
        this.assamString = assamString;
    }

    public String getBoardString() {
        return boardString;
    }

    public void setBoardString(String boardString) {
        this.boardString = boardString;
    }
}