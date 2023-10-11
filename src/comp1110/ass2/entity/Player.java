package comp1110.ass2.entity;

import javafx.scene.image.Image;

public class Player {
    private String name;//姓名
    private String playerID = "P";//每个player的string都是以”P“开始的
    private String colorID;//颜色ID
    private int rugID;//地毯ID——给每一块放的地毯一个ID
    private Image playerImg;//头像
    private Integer dirham;//迪拉姆数量
    private Integer rugCount;//玩家剩余地毯数量
    private boolean isRobot;//是否为机器人
    private  boolean isOver ;//是否已经结束游戏
    private  String playerStr;//玩家字符串



    public Player(String name, String colorID, Integer dirham, Integer rugCount , boolean isRobot) {
        this.name = name;
        this.colorID = colorID;
        this.dirham = dirham;
        this.rugCount = rugCount;
        this.isRobot = isRobot;

        rugID = 0;//初始地毯ID为0

        setPlayerStr();
    }


    /*
     * 属性修改
     * */

    public void setDirham(Integer dirham) {
        this.dirham = dirham;
        setPlayerStr();
    }

    public void setRugCount(Integer rugCount) {
        this.rugCount = rugCount;
        setPlayerStr();
    }

    public void setOver(boolean over) {
        isOver = over;
    }

    public void setPlayerStr(String playerStr) {
        this.playerStr = playerStr;
    }

    public void setPlayerImg(Image playerImg) {
        this.playerImg = playerImg;
    }

    private void setPlayerStr(){
        if (dirham%10==0){//两位数且大于等于10
            playerStr=playerID+colorID+"0"+dirham+""+rugCount+"i";
        }else if (rugCount%10==0){
            playerStr=playerID+colorID+dirham+"0"+rugCount+"i";
        }else if (dirham%10==0&&rugCount%10==0){
            playerStr=playerID+colorID+"0"+dirham+"0"+rugCount+"i";
        }else {
            playerStr=playerID+colorID+dirham+""+rugCount+"i";
        }

    }

    public void addRugID() {
        rugID+=1;//放一块地毯就ID加1
    }

    //获取相关属性
    public String getName() {
        return name;
    }

    public String getPlayerID() {
        return playerID;
    }

    public Image getPlayerImg() {
        return playerImg;
    }

    public Integer getDirham() {
        return dirham;
    }

    public Integer getRugCount() {
        return rugCount;
    }

    public boolean isRobot() {
        return isRobot;
    }

    public boolean isOver() {
        return isOver;
    }

    public String getColorID() {
        return colorID;
    }

    public String getPlayerStr() {
        return playerStr;
    }

    public int getRugID() {
        return rugID;
    }

}
