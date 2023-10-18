package comp1110.ass2.util;
/*
*@author: Jing Gu
*/
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringUtil {
    //获取板字符串，且将其存入集合
    //Gets the board string and stores it in the collection.

    public static List<String> splitBoardStrings(String gameStrings) {

        List<String> boardStrList = new ArrayList<>();

        // 使用正则表达式匹配B后面的字符串
        //Use regular expressions to match the string after B
        Pattern pattern = Pattern.compile("B(\\w+)");//Get floor strings获取地板字符串
        Matcher matcher = pattern.matcher(gameStrings);
        if (matcher.find()) {
            String bString = matcher.group(1);

            // 使用正则表达式匹配字母和数字的部分
            //Use regular expressions to match parts of letters and numbers
            Pattern letterPattern = Pattern.compile("[a-zA-Z]+\\d+");
            Matcher letterMatcher = letterPattern.matcher(bString);

            // 将匹配到的字母部分添加到集合中
            // add the matched letter parts to the set
            while (letterMatcher.find()) {
                String letter = letterMatcher.group();
                boardStrList.add(letter);
            }
        }
        return boardStrList;
    }


    //分隔地毯字符串,获取相关信息
    //Separate carpet strings and get related information.
    public static Object[] splitRugStrings(String rugString){//**修改
        Object[] rugInfo = new Object[7];
        rugInfo[0] = rugString.charAt(0);//rugColor
        rugInfo[1] = Integer.parseInt(rugString.substring(3, 4));//int x1 of posRug1
        rugInfo[2] = Integer.parseInt(rugString.substring(4, 5));//int y1 of posRug1
        rugInfo[3]= Integer.parseInt(rugString.substring(5, 6));//int x2 of posRug2
        rugInfo[4]= Integer.parseInt(rugString.substring(6, 7));//int y2 of posRug2
        rugInfo[5] = Integer.parseInt(rugString.substring(1, 2)) * 10 + Integer.parseInt(rugString.substring(2, 3));//rugID
        rugInfo[6] = rugString.substring(0, 3);//Abbreviated RugString
        return rugInfo;
    }


    //分隔玩家字符串，并将其放入集合
    //Separate player strings and put them into collections
    public static List<String> splitPlayerStrings(String gameString){

        List<String> playerStrList = new ArrayList<>();

        Pattern pattern = Pattern.compile("P.*?(i|o)");//结尾匹配i或者o
        Matcher matcher = pattern.matcher(gameString);
        while (matcher.find()){
            playerStrList.add(matcher.group());
        }

        return playerStrList;
    }


}

