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
    private String gameString ="Pc00700iPy00001oPp07601iPr03701iA06EBy12p29p29r22r20n00c20p21y08p23r23r26p26c20p21p18p23r23r26p26c19c29p01c22c22p19r19r19c29y17c28r24c23p13r13r03r00c28r27r02p13n00r03p27p27r27n00n00n00";
    private String assamString;

    private  Position position;
    private char direction;
    boolean keyup,keydown,keyleft , keyright;
    Image image;
    Direction dir;//util包中定义direction，为Assam的四个方向
    Map<String, Image> imageMap = new HashMap<>();

    public Assam(Direction dir, Map<String, Image> imageMap) {
        this.dir = dir;
        imageMap.put("N",new Image("comp1110/ass2/Image/Assam_N.png"));
        imageMap.put("S",new Image("comp1110/ass2/Image/Assam_S.png"));
        imageMap.put("W",new Image("comp1110/ass2/Image/Assam_W.png"));
        imageMap.put("E",new Image("comp1110/ass2/Image/Assam_E.png"));
    }

    public void pressed(KeyCode keyCode){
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
    public void relseased(KeyCode keyCode){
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
    public void redirect() {
        if (keyup && !keydown && !keyleft && !keyright) dir = Direction.up;
        else if (!keyup && keydown && !keyleft && !keyright) dir = Direction.down;
        else if (!keyup && !keydown && keyleft && !keyright) dir = Direction.left;
        else if (!keyup && !keydown && !keyleft && keyright) dir = Direction.right;


    }
    public Assam() {
        this.position = new Position(assamPos().getX(),assamPos().getY());
        this.direction = 'W';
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