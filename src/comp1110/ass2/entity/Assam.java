package comp1110.ass2.entity;

import comp1110.ass2.constant.Element;
import comp1110.ass2.constant.LoadStaticRes;
import comp1110.ass2.manager.GameManager;
import javafx.scene.image.Image;

public class Assam implements Element {
    private String assamID;//Assam开头的大写字母A
    private int aryRow, aryCol;//数组行列
    private double layoutX, layoutY;//数组画板横纵坐标
    private double cacheX, cacheY;//缓存绝对坐标（像素值）用于判断是否移动指定距离
    private String direction;//方向
    private Image asmImg;//图片

    private boolean asmBorder;//是否处于边界属性
    private int spillNum;//越界后移动的距离

    private String assamStr;//阿萨姆字符串
    public Assam() {
    }

    public Assam(String assamID, String position, String direction) {//Assam的初始构造器


        if (position.length() == 2) {
            aryRow = Integer.parseInt(position.substring(0, 1));
            aryCol = Integer.parseInt(position.substring(1, 2));
        } else {
            throw new RuntimeException("传入位置参数阿萨姆坐标position异常");
        }

        this.assamID = assamID;
        this.direction = direction;


        //画板坐标计算
        this.layoutX = BOARD_WIDTH * aryCol + BOARD_GAP * (aryCol + 1) + ASSAM_GAP;
        this.layoutY = BOARD_WIDTH * aryRow + BOARD_GAP * (aryRow + 1) + ASSAM_GAP;

        //判断阿萨姆是否处边界
        isAsmBorder();//初始就要判断Assam的位置是否正确
        setAssamStr();
    }


    //阿萨姆移动
    public void asmMove() {

        switch (direction) {
            case "N" -> layoutY -= 1;
            case "S" -> layoutY += 1;
            case "W" -> layoutX -= 1;
            case "E" -> layoutX += 1;
        }

    }

    //判断阿萨姆是否已经移动指定距离
    public boolean isMoveDis(int num) {
        double sum = num * BOARD_WIDTH + num * BOARD_GAP;
        if (layoutX + sum == cacheX || layoutX - sum == cacheX || layoutY + sum == cacheY || layoutY - sum == cacheY) {
            return true;//只沿着一个方向移动，要么是layoutX变化要么是layoutY变化
        }
        return false;
    }

    //阿萨姆掉头
    public char[] turnRound() {

        switch (direction) {
            //上移掉头
            case "N" -> {
                if (aryCol % 2 == 0) {//偶数
                    //双列
                    if (aryCol == 6) {
                        return "ESW".toCharArray();//最边缘处，转个圈回来
                    } else {
                        return "ES".toCharArray();//0，2，4的情况，右转弯回到棋盘
                    }
                } else {
                    return "WS".toCharArray();//奇数情况，左转弯回到棋盘
                }
            }
            case "S" -> {
                if (aryCol % 2 == 0) {
                    //双列
                    if (aryCol == 0) {
                        return "WNE".toCharArray();
                    } else {
                        return "WN".toCharArray();
                    }
                } else {
                    return "EN".toCharArray();
                }
            }
            case "W" -> {
                if (aryRow % 2 == 0) {
                    //双列
                    if (aryRow == 6) {
                        return "SEN".toCharArray();
                    } else {
                        return "SE".toCharArray();
                    }
                } else {
                    return "NE".toCharArray();
                }
            }
            case "E" -> {
                if (aryRow % 2 == 0) {
                    //双列
                    if (aryRow == 0) {
                        return "NWS".toCharArray();
                    } else {
                        return "NW".toCharArray();
                    }
                } else {
                    return "SW".toCharArray();
                }
            }

        }
        return null;
    }

    //判断阿萨姆是否越界，以及阿萨姆越界后移动的距离
    public boolean isAsmCrossBorder(int diceNum){//骰子的数据

        switch (direction) {

            case "N" -> {
                if (aryRow-diceNum<0){
                    setSpillNum((aryRow-diceNum)*-1);//单独取出超出边界的数字
                    return true;
                }
            }
            case "S" -> {
                if (diceNum+aryRow>6){
                    setSpillNum(diceNum+aryRow-6);
                    return true;
                }
            }
            case "W" -> {
                if (aryCol-diceNum<0){
                    setSpillNum((aryRow-diceNum)*-1);
                    return true;
                }
            }
            case "E" -> {
                if (aryCol+aryRow>0){
                    setSpillNum(diceNum+aryCol-6);
                    return true;
                }
            }
        }
        return false;
    }

    //判断阿萨姆是否处于界外
    public boolean isAsmOverflow(){

        if (layoutX<5||layoutX>623||layoutY<5||layoutY>623){
            return true;
        }
        return false;
    }

    //根据绝对坐标修该阿萨姆数组坐标
//    public void setAsmAryXY(double layoutX, double layoutY) {
//
//        Board[][] boardArray = GameManager.getBoardArray();
//
//        for (Board[] boards : boardArray) {//遍历每一行
//            for (Board board : boards) {//遍历每一行中的每个数组
//                if (layoutX == board.getLayoutX() + ASSAM_GAP && layoutY == board.getLayoutY() + ASSAM_GAP) {
//                    aryRow = board.getAryRow();
//                    aryCol = board.getAryCol();//将Assam坐标和棋盘坐标对应
//                    isAsmBorder();
//                    setAssamStr();
//                    return;
//                }
//            }
//        }
//
//    }

    //判断阿萨姆是否处于边界线
    private void isAsmBorder() {

        switch (direction) {
            case "N" -> {
                if (aryRow == 0) {
                    asmBorder = true;
                }
            }
            case "S" -> {
                if (aryRow == 6) {
                    asmBorder = true;
                }
            }
            case "W" -> {
                if (aryCol == 0) {
                    asmBorder = true;
                }
            }
            case "E" -> {
                if (aryCol == 6) {
                    asmBorder = true;
                }
            }

            default -> {
                asmBorder = false;
            }

        }

    }



   //修改属性
    public void setCacheX(double cacheX) {
        this.cacheX = cacheX;
    }

    public void setCacheY(double cacheY) {
        this.cacheY = cacheY;
    }

    public void setDirection(String direction) {
        this.direction = direction;
        asmImg = LoadStaticRes.getAsmImgMap().get(direction);//根据方向加载不同的Assam图片
        setAssamStr();//刷新assam的string
    }

    public void setSpillNum(int spillNum) {//*超出边界的数字
        this.spillNum = spillNum;
    }

    public void setAssamStr(String assamStr) {
        this.assamStr = assamStr;
    }

    private void setAssamStr() {
        assamStr = assamID + String.valueOf(aryRow) + String.valueOf(aryCol) + direction;//返回Assam的String
    }

    public void setAsmImg(Image asmImg) {
        this.asmImg = asmImg;
    }

    /*
     * 属性的返回
     * */
    public String getAssamID() {
        return assamID;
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

    public double getCacheX() {
        return cacheX;
    }

    public double getCacheY() {
        return cacheY;
    }

    public String getDirection() {
        return direction;
    }

    public Image getAsmImg() {
        return asmImg;
    }

    public int getSpillNum() {
        return spillNum;
    }

    public boolean getAsmBorder() {
        return asmBorder;
    }

    public String getAssamStr() {
        return assamStr;
    }


    public void setAsmAryXY(double layoutX, double layoutY) {
        this.layoutX = layoutX;
        this.layoutY = layoutY;
    }
}
