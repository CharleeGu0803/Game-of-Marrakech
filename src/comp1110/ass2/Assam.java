package comp1110.ass2;

import java.util.Scanner;

public class Assam {
    private String posAssam;
    private char direction;
    private String gameString;
    private String assamString;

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

    public char getDirection() {return direction;}
    public char colorJudgement() { // 判断移动后对应的毯子颜色
        return 'W'; // 例如，W代表白色
    }

    public void setDirection() {
        Scanner scanner = new Scanner(System.in);
        int i = scanner.nextInt();
        //数字代表移动方向

    }
    public Position assamPos(){//获取Assam当前位置
        Gamestate gamestate = new Gamestate(gameString);
        this.assamString = gamestate.getAssamString();
        int x = Integer.parseInt(assamString.substring(0,1));
        int y = Integer.parseInt(assamString.substring(1,2));
        return new Position(x,y);
    }
    public char assamDire(){//获取Assam当前方向，用字符串表示的方向不是特别好？需改进
        Gamestate gamestate = new Gamestate(gameString);
        this.assamString = gamestate.getAssamString();
        this.direction = assamString.charAt(2);
        return direction;
    }

}
