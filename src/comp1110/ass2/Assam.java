package comp1110.ass2;

import comp1110.ass2.util.Direction;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import comp1110.ass2.util.Group;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;

public class  Assam {
    private String posAssam;
    private String gameString ="Pc03014iPy03014iPp03015iPr03015iA46SBr00y01r02r03c04c05p00p00n00n00n00n00n00n00n00n00n00n00n00n00n00n00n00c00c00n00n00n00n00n00n00n00n00n00n00r00r00n00n00n00n00n00n00n00n00n00n00n00n00";
    private String assamString;

    private  Position position;
    private char direction;
    boolean keyup,keydown,keyleft , keyright;
    Image image;
    Direction dir;//util包中定义direction，为Assam的四个方向
    Map<String, Image> imageMap = new HashMap<>();

    public Assam(Direction dir, Map<String, Image> imageMap) {
        this.dir = dir;
        imageMap.put("N",new Image("comp1110/ass2/Image/Assam_N.png"));//*****图片方向没改过来
        imageMap.put("S",new Image("comp1110/ass2/Image/Assam_S.png"));
        imageMap.put("W",new Image("comp1110/ass2/Image/Assam_W.png"));
        imageMap.put("E",new Image("comp1110/ass2/Image/Assam_E.png"));
    }

    public void pressed(KeyCode keyCode){//人工选择方向“按”
        switch(keyCode) {
            case N :
                keyup = true;
                break;
            case S :
                keydown = true;
                break;
            case W :
                keyleft = true;
                break;
            case E :
                keyright = true;
                break;
        }
        redirect();
    }
    public void relseased(KeyCode keyCode){//人工选择方向“松”
        switch(keyCode) {
            case N :
                keyup = false;
                break;
            case S :
                keydown = false;
                break;
            case W :
                keyleft = false;
                break;
            case E :
                keyright = false;
                break;
        }
        redirect();
    }
    public void redirect() {//结合前面方法判断按键是否正确，即只能按一种，不可以同时按两个方向
        if (keyup && !keydown && !keyleft && !keyright) dir = Direction.up;
        else if (!keyup && keydown && !keyleft && !keyright) dir = Direction.down;
        else if (!keyup && !keydown && keyleft && !keyright) dir = Direction.left;
        else if (!keyup && !keydown && !keyleft && keyright) dir = Direction.right;


    }
    public Assam() {//构造器
        this.position = new Position(assamPos().getX(),assamPos().getY());//assam的位置
        this.direction = 'W';//开始时的默认方向
    }
    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public Assam(String posAssam, char direction) {
        this.posAssam = posAssam;
        this.direction = direction;
    }

    public String getPosAssam() {
        return posAssam;
    }

    public void setPosAssam(String posAssam) {
        this.posAssam = posAssam;
    }

    public Position assamPos() {//获取Assam当前位置
        Gamestate gamestate = new Gamestate(gameString);
        this.assamString = gamestate.getAssamString();
        int x = Integer.parseInt(assamString.substring(0, 1));
        int y = Integer.parseInt(assamString.substring(1, 2));
        return new Position(x, y);
    }

    public char assamDire() {//获取Assam当前方向，用字符串表示的方向不是特别好？需改进
        Gamestate gamestate = new Gamestate(gameString);
        this.assamString = gamestate.getAssamString();
        this.direction = assamString.charAt(2);
        return direction;
    }

    public String getGameString() {
        return gameString;
    }

//    public void setDirection() {//Assam需要前进的方向
//        System.out.println("please chose the direction（N,E,S,W）:");
//        Scanner scanner = new Scanner(System.in);
//        char a = scanner.next().charAt(0);
//    }
}