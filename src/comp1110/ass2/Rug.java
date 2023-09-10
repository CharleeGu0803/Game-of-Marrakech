package comp1110.ass2;

public class Rug {
    private char color;//毯子的颜色
    private Position posRug1;//两块毯子连在一起，这是部分1的坐标
    private Position posRug2;//这是部分2的坐标
    private int rugID;//毯子的id，放置的第一块毯子id为1，第二块为2，以此类推

    public Rug(char color, Position posRug1, Position posRug2, int rugID) {
        this.color = color;
        this.posRug1 = posRug1;
        this.posRug2 = posRug2;
        this.rugID = rugID;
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
    public boolean isOnBoard(Position p1,Position p2) {//判断毯子是否在棋盘上
        if (p1.getX() < 8 && p1.getX() >= 0 && p1.getY() < 8 && p1.getY() >= 0 && p2.getX() < 8 && p2.getX() >= 0 && p2.getY() < 8 && p2.getY() >= 0) {
            return true;
        } else {
            return false;
        }
    }
}
