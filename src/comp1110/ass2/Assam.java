package comp1110.ass2;

import comp1110.ass2.util.Direction;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class  Assam {
    private String posAssam;
    private char direction;
    private String gameString;
    private String assamString;

    private  Position position;

    public Assam() {
        this.position = new Position(4,4);
    }
    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    Direction dir;//util包中定义direction，为Assam的四个方向
    Map<String, Image> imageMap = new HashMap<>();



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

    public void setDirection() {//Assam需要前进的方向
        System.out.println("please chose the direction（N,E,S,W）:");
        Scanner scanner = new Scanner(System.in);
        char a = scanner.next().charAt(0);
    }
}