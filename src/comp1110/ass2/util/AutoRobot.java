package comp1110.ass2.util;

import comp1110.ass2.Marrakech;
import comp1110.ass2.entity.Assam;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class AutoRobot {
    //判断放置地毯的最佳位置
    public static String autoPlaceRug(Assam assam, String gameState) {

        /*
         * 第一步,获取所有可放置地毯的坐标
         * 比较粗暴
         * 每个板横纵放地毯比对一次，判断是否可放置
         *
         * 地毯坐标C021626，此方法只需要返回坐标，所以地毯字符串可以为XXX1626
         * */

        String rugString;
        //可放置的地毯字符串集合
        List<String> trueRugList = new ArrayList<>();

        //生成虚拟地毯字符串,得到所有目前可放置的地毯坐标
        for (int i = 0; i < 7; i++) {

            for (int j = 0; j < 7; j++) {


                if (i == 6 && j != 6) {
                    //如果生成至第六行,则垂直方向无需再生成地毯
                    rugString = "XXX" + i + "" + j + "" + i + "" + (j + 1) + "";

                    if (Marrakech.isPlacementValid(gameState,rugString)){
                        trueRugList.add(rugString);
                    }
                } else if (j == 6 && i != 6) {
                    //生成至第6列时，水平方向无需再生成地毯
                    //垂直地毯
                    rugString = "XXX" + i + "" + j + "" + (i + 1) + "" + j;


                    if (Marrakech.isPlacementValid(gameState,rugString)){
                        trueRugList.add(rugString);
                    }
                } else if (i != 6 && j != 6) {
                    //水平地毯
                    rugString = "XXX" + i + "" + j + "" + i + "" + (j + 1) + "";

                    if (Marrakech.isPlacementValid(gameState,rugString)){
                        trueRugList.add(rugString);
                    }

                    //垂直地毯
                    rugString = "XXX" + i + "" + j + "" + (i + 1) + "" + j;

                    if (Marrakech.isPlacementValid(gameState,rugString)){
                        trueRugList.add(rugString);
                    }

                }

            }


        }


        /*
         * 1、骰子概率，2，3 概率为1/3；1，4 概率为1/6；所以优先考虑覆盖阿萨姆朝向所在的2，3位置
         * */


        for (int i = 1; i <= 4; i++) {

            //阿萨姆是否越界判断
            boolean asmCrossBorder = assam.isAsmCrossBorder(i);

            //1、如果越界

        }

        /*
         * 待优化，这里只是简单取随机
         * */

        int i = new Random().nextInt(trueRugList.size()-1);

        return trueRugList.get(i);
    }
    //机器人转向
    public static String autoVeer(Assam assam,String gameState){
        //定义转向数组
        int[] directionNum = {90,0,-90};
        int i = new Random().nextInt(3);
        return Marrakech.rotateAssam(assam.getAssamStr(),directionNum[i]).substring(3,4);
    }

}
