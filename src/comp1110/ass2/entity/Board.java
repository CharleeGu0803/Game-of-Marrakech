package comp1110.ass2.entity;
/*
*@author: Jing Gu
*/
import comp1110.ass2.constant.Element;
import javafx.scene.image.Image;

public class Board implements Element {
    private char boarID;//Carpet ID, default n, overridden in case of color This value becomes the carpet's colorID
    //地毯ID，默认为n，被覆盖情况下为颜色该值变成地毯的colorID
    private int aryRow, aryCol;//Array horizontal and vertical relative coordinates
    // 数组横纵相对坐标
    private double layoutX, layoutY;//Map absolute horizontal and vertical coordinates
    // 地图横纵绝对坐标
    private Image boardImg;//Pictures of flooring
    // 地板的图片
    private Rug rug;//Carpet objects for overlay panels
    // 覆盖板的地毯对象
    private String boardStr;//board string
    // 板字符串

    public Board() {
    }
    public Board(String position) {

        //attribute assignment属性赋值
        if (position.length() == 2) {
            aryRow = Integer.parseInt(position.substring(0, 1));
            aryCol = Integer.parseInt(position.substring(1, 2));
        } else {
            throw new RuntimeException("Incoming parameter board position coordinate position exception");
        }
        this.boarID = 'n';

        //Image Assignment图片赋值
        boardImg = new Image("image/Board/board.png");

        //Floor Absolute Coordinates Initialization - Vertex in the Upper Left Corner of the Square
        // 地板绝对坐标初始化-方块左上角的顶点
        this.layoutX = aryCol * (BOARD_WIDTH + BOARD_GAP) + BOARD_GAP;
        this.layoutY = aryRow * (BOARD_WIDTH + BOARD_GAP) + BOARD_GAP;

        setBoardStr();//私有方法可以被同一类中的其他方法中直接调用，而无需创建类的对象

    }

    public void setRug(Rug rug) {
        this.rug = rug;
        setBoardStr();//Refresh String刷新字符串
    }

    //返回木板的当前字符串
    private void setBoardStr() {
        if (rug == null) {
            this.boardStr = boarID + String.valueOf(0) + String.valueOf(0);//n00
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
