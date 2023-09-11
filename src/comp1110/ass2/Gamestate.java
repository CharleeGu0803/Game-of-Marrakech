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
        this.playerString= sp1[0];//player string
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
    //    public void splitplayer(){
//
//        if(numP >= 2) {
//            char[] p1str = spPlayers[0].toCharArray();
//            Player player1 = new Player();
//            player1.setPlayColor(p1str[0]);
//            player1.setDirhams(p1str[1] * 100 + p1str[2] * 10 + p1str[3]);
//            player1.setNum_Rug(p1str[4] * 10 + p1str[5]);
//            player1.setInGame(p1str[6] == 'i');
//
//            char[] p2str = spPlayers[1].toCharArray();
//            Player player2 = new Player();
//            player2.setPlayColor(p2str[0]);
//            player2.setDirhams(p2str[1] * 100 + p2str[2] * 10 + p2str[3]);
//            player2.setNum_Rug(p2str[4] * 10 + p2str[5]);
//            player2.setInGame(p2str[6] == 'i');
//            if (numP >= 3) {
//                char[] p3str = spPlayers[2].toCharArray();
//                Player player3 = new Player();
//                player3.setPlayColor(p3str[0]);
//                player3.setDirhams(p3str[1] * 100 + p3str[2] * 10 + p3str[3]);
//                player3.setNum_Rug(p3str[4] * 10 + p3str[5]);
//                player3.setInGame(p3str[6] == 'i');
//                if (numP == 4) {
//                    char[] p4str = spPlayers[3].toCharArray();
//                    Player player4 = new Player();
//                    player4.setPlayColor(p4str[0]);
//                    player4.setDirhams(p4str[1] * 100 + p4str[2] * 10 + p4str[3]);
//                    player4.setNum_Rug(p4str[4] * 10 + p4str[5]);
//                    player4.setInGame(p4str[6] == 'i');
//                }
//            }
//        }
//    }
}
