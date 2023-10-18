package comp1110.ass2.util;

import comp1110.ass2.constant.Element;
import comp1110.ass2.entity.Board;
import comp1110.ass2.manager.GameManager;
import comp1110.ass2.util.Constants;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static comp1110.ass2.constant.Element.BOARD_WIDTH;

public class BoardUtil implements Element {
    public static void main(String[] args) {

    }
    public static Board getBoardByClick(double x, double y) {//根据鼠标的点击的坐标返回一个游戏对象Board

        Board[][] boardArray = GameManager.getBoardArray();

        for (int i = 0; i < boardArray.length; i++) {

            //首先匹配数组行，判断y坐标是否与板匹配
            Board boardRow = boardArray[i][0];
            //点击的位置是随机的，只要在板内即可
            if (y >= boardRow.getLayoutY() && y <= boardRow.getLayoutY() + BOARD_WIDTH) {//坐标代表的是方块左上角顶点

                for (int j = 0; j < boardArray[i].length; j++) {
                    //其次开始匹配数组列，判断X坐标是否与板匹配
                    Board boardColumn = boardArray[i][j];
                    if (x >= boardColumn.getLayoutX() && x <= boardColumn.getLayoutX() + BOARD_WIDTH) {
                        //运行至此处已经确定所点击板块对象
                        return boardArray[i][j];
                    }
                }

                //x坐标未匹配板块
                return null;
            }

        }

        //y坐标未匹配板块
        return null;
    }

    /*
     * 获取表面的地毯对象（地毯首尾均未被覆盖的情况）
     * 参数为一个数组带位置的板字符串类型的集合
     * 用于找出板的颜色ID和地毯ID相投的字符串，并转化为地毯
     * 如P0100，P0110 可被拼接成P010010
     * 并组合成一个新的字符串
     * */
    public static List<String> getSurfaceRug(List<String> borderStr) {
        Map<String, List<String>> map = new HashMap<>();
        // Populate the map with keys as the first 3 characters of the strings and values as the list of all matching strings.
        for (String str : borderStr) {
            String key = str.substring(0, 3);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
        List<String> surfaceRugList = new ArrayList<>();
        for (List<String> matchedStrings : map.values()) {
            if (matchedStrings.size() > 1) {
                for (int i = 0; i < matchedStrings.size(); i++) {
                    for (int j = i + 1; j < matchedStrings.size(); j++) {
                        surfaceRugList.add(matchedStrings.get(i) + matchedStrings.get(j).substring(3, 5));
                    }
                }
            }
        }
        return surfaceRugList;
    }

    //返回target的相邻元素数量
    public static int countConnectedElements(String[][] array, int row, int col, String target) {
        int rows = array.length;
        int cols = array[0].length;
        boolean[][] visited = new boolean[rows][cols];
        //创建一个布尔类型的二维数组visited，用于标记数组中的元素是否已经被访问过，
        //初始时，所有元素都被初始化为false，表示尚未被访问
        return dfs(array, visited, row, col, target);//调用dfs方法，并返回dfs方法执行后的结果
    }
    private static int dfs(String[][] array, boolean[][] visited, int row, int col, String target) {
        if (row < 0 || row >= array.length || col < 0 || col >= array[0].length) {
            return 0;//查当前位置是否越界，是否超出了数组的边界。如果是的话，返回0，表示没有相邻元素。
        }
        if (visited[row][col]) {//这个条件检查当前位置是否已经被访问过，如果是的话，返回0，因为不需要重复计算相邻元素。
            return 0;
        }
        if (!array[row][col].equals(target)) {
            return 0;
        }
        visited[row][col] = true;
        int count = 1;
        count += dfs(array, visited, row - 1, col, target);
        count += dfs(array, visited, row + 1, col, target);
        count += dfs(array, visited, row, col - 1, target);
        count += dfs(array, visited, row, col + 1, target);
        return count;
    }
}
