package comp1110.ass2.constant;


import comp1110.ass2.entity.Player;


import java.util.ArrayList;
import java.util.List;

//用于创建游戏时玩家对象传递
public class InitPlayer {



    private static List<Player> InitPlayerList = new ArrayList<>();


    public static List<Player> getInitPlayerList() {
        return InitPlayerList;
    }

    public static void addInitPlayer(Player player) {
        InitPlayerList.add(player);
    }
}
