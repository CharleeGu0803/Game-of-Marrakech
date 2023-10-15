package comp1110.ass2.entity;

import comp1110.ass2.constant.Element;
import javafx.scene.image.Image;

import java.util.HashMap;
import java.util.Map;

public class Rug implements Element {
    private String rugID;
    private char colorID;

    private int begAryRow, begAryCol;
    private int endAryRow, endAryCol;
    private double layoutX, layoutY;

    private Image rugImg;
    private String rugImgHV;//获取地毯方向，vertical or horizontal
    private String rugStr;

    private static final Map<String, Image> rugImgMap;

    //将地毯的不同种类与其对应的图像关联起来，以便在程序中调用来获取相应的图像
    //后续代码可以通过使用"ch"作为键来从"rugImgMap"中获取对应的Image对象，而不必再次读取图像文件。
    static {
        rugImgMap = new HashMap<>();
        rugImgMap.put("ch", new Image("Rug/cyanH.png"));//color:cyan,direction:horizontal
        rugImgMap.put("cv", new Image("Rug/cyanV.png"));
        rugImgMap.put("ph", new Image("Rug/purpleH.png"));
        rugImgMap.put("pv", new Image("Rug/purpleV.jpeg"));
        rugImgMap.put("rh", new Image("Rug/redH.png"));
        rugImgMap.put("rv", new Image("Rug/redV.jpeg"));
        rugImgMap.put("yf", new Image("Rug/yellowH.png"));
        rugImgMap.put("yv", new Image("Rug/yellowV.jpeg"));
    }

    public Rug() {
    }
    public Rug(String rugID, char colorID, String position) {

        this.colorID = colorID;

        if (position.length() == 4) {
            begAryRow = Integer.parseInt(position.substring(0, 1));//第一块地毯横坐标
            begAryCol = Integer.parseInt(position.substring(1, 2));//第一块地毯纵坐标
            endAryRow = Integer.parseInt(position.substring(2, 3));//第二块地毯横坐标
            endAryCol = Integer.parseInt(position.substring(3, 4));//第二块地毯纵坐标
        } else {
            throw new RuntimeException("传入位置参数地毯坐标position异常");
        }


        //判断地毯方向，并判断坐标是否首尾倒置，如是则将顺序调回
        if (begAryRow == endAryRow && (begAryCol - endAryCol == 1 || endAryCol - begAryCol == 1)) {
            //行相同，则地毯为水平放置
            this.rugImg = rugImgMap.get(colorID + "h");
            this.rugImgHV = "h";
            //判断地毯首位是否需要调换位置（如果点击顺序调转的话，则需要调整位置）
            if (begAryCol > endAryCol) {
                int num;
                num = begAryCol;
                begAryCol = endAryCol;
                endAryCol = num;
            }
        } else if (begAryCol == endAryCol && (begAryRow - endAryRow == 1 || endAryRow - begAryRow == 1)) {
            //列相同，则地毯为垂直放置
            this.rugImg = rugImgMap.get(colorID + "v");
            this.rugImgHV = "v";

            //判断地毯首位是否需要调换位置（如果点击顺序调转的话，则需要调整位置）
            if (begAryRow > endAryRow) {
                int num;
                num = begAryRow;
                begAryRow = endAryRow;
                endAryRow = num;
            }

        }

        //地毯的绝对坐标——像素值
        layoutX = begAryCol * (BOARD_WIDTH + BOARD_GAP) + BOARD_GAP + RUG_GAP;
        layoutY = begAryRow * (BOARD_WIDTH + BOARD_GAP) + BOARD_GAP + RUG_GAP;

        //如果地毯ID为个位数则返回的字符串前方加0
        if (rugID.length() == 1) {
            this.rugID = "0" + rugID;
        } else {
            this.rugID = rugID;
        }
        //返回地毯的字符串，例如“c031213”,防止int相加用value of固定字符串格式
        this.rugStr = this.colorID + this.rugID + String.valueOf(begAryRow) + String.valueOf(begAryCol) + String.valueOf(endAryRow) + String.valueOf(endAryCol);
    }

    public String getRugID() {
        return rugID;
    }

    public char getColorID() {
        return colorID;
    }

    public int getBegAryRow() {
        return begAryRow;
    }

    public int getBegAryCol() {
        return begAryCol;
    }

    public int getEndAryRow() {
        return endAryRow;
    }

    public int getEndAryCol() {
        return endAryCol;
    }

    public double getLayoutX() {
        return layoutX;
    }

    public double getLayoutY() {
        return layoutY;
    }

    public Image getRugImg() {
        return rugImg;
    }

    public String getRugImgHV() {
        return rugImgHV;
    }

    public String getRugStr() {
        return rugStr;
    }

    public void setRugID(String rugID) {
        this.rugID = rugID;
    }
}
