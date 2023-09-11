package comp1110.ass2;

import java.util.Scanner;

public class Assam {
    private String posAssam;
    private char direction;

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
}
