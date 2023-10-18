package comp1110.ass2.constant;
/*
*@author1: Jiaxin Xiao
*@author2: Jing Gu
*/
import javafx.scene.image.Image;

import java.util.HashMap;
import java.util.Map;

public class LoadStaticRes {
    private static Map<String, Image> asmImgMap;//Assam Pictures Collection阿萨姆图片集合
    private static Map<String, Image> playerImgMap;
    private static Map<String, Image> rugImgMap;

    private static Image boardImg;
    private static Image robotImg;


    static {

        asmImgMap = new HashMap<>();
        //Pictures in four directions四个方向的图片
        asmImgMap = new HashMap<>();
        asmImgMap.put("N", new Image("image/Assam/N.png"));//up上
        asmImgMap.put("S", new Image("image/Assam/S.png"));//down下
        asmImgMap.put("W", new Image("image/Assam/W.png"));//left左
        asmImgMap.put("E", new Image("image/Assam/E.png"));//right右


        playerImgMap = new HashMap<>();
        playerImgMap.put("c", new Image("Player/C.png"));
        playerImgMap.put("p", new Image("Player/P.png"));
        playerImgMap.put("r", new Image("Player/R.png"));
        playerImgMap.put("y", new Image("Player/Y.png"));


        rugImgMap = new HashMap<>();
        rugImgMap.put("ch", new Image("Rug/cyanH.png"));//感觉这个没调用成功
        rugImgMap.put("cv", new Image("Rug/cyanV.png"));
        rugImgMap.put("ph", new Image("Rug/purpleH.png"));
        rugImgMap.put("pv", new Image("Rug/purpleV.jpeg"));
        rugImgMap.put("rh", new Image("Rug/redH.png"));
        rugImgMap.put("rv", new Image("Rug/redV.jpeg"));
        rugImgMap.put("yh", new Image("Rug/yellowH.png"));
        rugImgMap.put("yv", new Image("Rug/yellowV.jpeg"));


        boardImg = new Image("image/Board/board.png");
        robotImg = new Image("/image/logo.png");
    }


    public static Map<String, Image> getAsmImgMap() {
        return asmImgMap;
    }

    public static Map<String, Image> getPlayerImgMap() {
        return playerImgMap;
    }

    public static Map<String, Image> getRugImgMap() {
        return rugImgMap;
    }

    public static Image getBoardImg() {
        return boardImg;
    }

    public static Image getRobotImg() {
        return robotImg;
    }

}
