package comp1110.ass2.entity;

import comp1110.ass2.constant.Element;
import javafx.scene.image.Image;

public class Board implements Element {
    private char boarID;//地毯ID，默认为n，被覆盖情况下为颜色该值变成地毯的colorID
    private int aryRow, aryCol;//数组横纵相对坐标
    private double layoutX, layoutY;//地图横纵绝对坐标
    private Image boardImg;//地板的图片
    private Rug rug;//覆盖板的地毯对象
    private String boardStr;//板字符串

    public Board() {
    }
    public Board(String position) {

        //属性赋值
        if (position.length() == 2) {
            aryRow = Integer.parseInt(position.substring(0, 1));
            aryCol = Integer.parseInt(position.substring(1, 2));
        } else {
            throw new RuntimeException("传入参数板位置坐标position异常");
        }
        this.boarID = 'n';

        //图片赋值
        boardImg = new Image("image/Board/board.png");

        //地板绝对坐标初始化-方块左上角的顶点
        this.layoutX = aryCol * (BOARD_WIDTH + BOARD_GAP) + BOARD_GAP;
        this.layoutY = aryRow * (BOARD_WIDTH + BOARD_GAP) + BOARD_GAP;

        setBoardStr();//私有方法可以被同一类中的其他方法中直接调用，而无需创建类的对象

    }

    public void setRug(Rug rug) {
        this.rug = rug;
        setBoardStr();//刷新字符串
    }

    //返回木板的当前字符串
    private void setBoardStr() {
        if (rug == null) {
            this.boardStr = boarID + String.valueOf(0) + String.valueOf(0);//即为n00
        } else {
            boarID = rug.getColorID();
            this.boardStr = boarID + rug.getRugID();//abbreviated rug string
        }
    }

    public char getBoarID() {
        return boarID;
    }

    public int getAryRow() {
        return aryRow;
    }

    public int getAryCol() {
        return aryCol;
    }

    public double getLayoutX() {
        return layoutX;
    }

    public double getLayoutY() {
        return layoutY;
    }

    public Image getBoardImg() {
        return boardImg;
    }

    public Rug getRug() {
        return rug;
    }

    public String getBoardStr() {
        return boardStr;
    }
}
