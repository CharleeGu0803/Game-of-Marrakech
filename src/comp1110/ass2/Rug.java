package comp1110.ass2;

import java.util.HashMap;

public class Rug {
    private char color;//毯子的颜色
    private Position posRug1;//两块毯子连在一起，这是部分1的坐标
    private Position posRug2;//这是部分2的坐标
    private int rugID;//毯子的id，放置的第一块毯子id为1，第二块为2，以此类推
    private String rugString;
    private String conColID;//毯子的颜色和毯子id结合的字符串，用来判断毯子的唯一性


    public Rug(char color, Position posRug1, Position posRug2, int rugID) {
        this.color = color;
        this.posRug1 = posRug1;
        this.posRug2 = posRug2;
        this.rugID = rugID;

    }

    public Rug(String rugString) {//将rugString转换为rug的相关属性，方便直接调用
        this.rugString = rugString;
        this.color = rugString.charAt(0);
        int x1 = Integer.parseInt(rugString.substring(3, 4));
        int y1 = Integer.parseInt(rugString.substring(4, 5));
        int x2 = Integer.parseInt(rugString.substring(5, 6));
        int y2 = Integer.parseInt(rugString.substring(6, 7));
        this.posRug1 = new Position(x1, y1);
        this.posRug2= new Position(x2, y2);
        this.rugID = Integer.parseInt(rugString.substring(1, 2)) * 10 + Integer.parseInt(rugString.substring(2, 3));
        this.conColID = rugString.substring(0, 3);
        HashMap<Object, Object> objectObjectHashMap = new HashMap<>();
    }


    public char getColor() {
        return color;
    }

    public void setColor(char color) {
        this.color = color;
    }

    public Position getPosRug1() {
        return posRug1;
    }

    public void setPosRug1(Position posRug1) {
        this.posRug1 = posRug1;
    }

    public Position getPosRug2() {
        return posRug2;
    }

    public void setPosRug2(Position posRug2) {
        this.posRug2 = posRug2;
    }

    public int getRugID() {
        return rugID;
    }

    public void setRugID(int rugID) {
        this.rugID = rugID;
    }

    public String getRugString() {
        return rugString;
    }

    public void setRugString(String rugString) {
        this.rugString = rugString;
    }

    public String getConColID() {
        return conColID;
    }

    public void setConColID(String conColID) {
        this.conColID = conColID;
    }

    public boolean isOnBoard() {//判断毯子是否在棋盘上
        if (posRug1.getX() < 7 && posRug1.getX() >= 0 && posRug1.getY() < 7 && posRug1.getY() >= 0 && posRug2.getX() < 7 && posRug2.getX() >= 0 && posRug2.getY() < 7 && posRug2.getY() >= 0) {
            return true;
        } else {
            return false;
        }
    }

}
