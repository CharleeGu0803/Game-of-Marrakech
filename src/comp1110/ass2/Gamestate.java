package comp1110.ass2;

import javax.xml.crypto.dsig.keyinfo.KeyValue;
import java.util.HashMap;
import java.util.Map;

public class Gamestate {
//    private String gameString;
    private String gameString;//"Pc00700iPy00001oPp07601iPr03701iA06EBy12p29p29r22r20n00c20p21y08p23r23r26p26c20p21p18p23r23r26p26c19c29p01c22c22p19r19r19c29y17c28r24c23p13r13r03r00c28r27r02p13n00r03p27p27r27n00n00n00";

    private String playerString;
    private String assamString;
    private String boardString = new String();
    private String rugString ;
    private String[] rugSplit=new String[1000];
    private String key,value;

    private HashMap<String, String> rug_result = new HashMap<>();



    public Gamestate(String gameString) {
        this.gameString = gameString;

        //Split the gameString into three parts
        String[] sp1 = getGameString().split("A");
        this.playerString = sp1[0];//player string
        String spRight = sp1[1];

        String[] sp2 = spRight.split("B");
        this.assamString = sp2[0];//Assam string without the first character 'A'
        this.boardString = sp2[1];//Board string without the first character 'B'

        for (int i = 0; i < boardString.length() - 2; i += 3) {
            rugSplit[i] = boardString.substring(i,i+3);
            value = rugSplit[i].substring(0,1);
            key = rugSplit[i].substring(1,3);
            rug_result.put(key,value);
        }
    }
//    public String getRugPosition(){
//        new Position(Integer.parseInt(key.substring(0,1)),Integer.parseInt(key.substring(1,2)));
//        return
//    }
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