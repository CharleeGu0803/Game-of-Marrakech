package controller;

import comp1110.ass2.constant.InitPlayer;
import comp1110.ass2.entity.Player;
import comp1110.ass2.manager.SceneManager;
import javafx.fxml.FXML;

public class IndexController {

    @FXML
    void newGameAction(){
        InitPlayer.addInitPlayer(new Player("玩家1", "c", 3, 3, false));
        InitPlayer.addInitPlayer(new Player("玩家2", "p", 3, 3, false));
        //InitPlayer.addInitPlayer(new Player("玩家3", "r", 30, 15, false));
        //InitPlayer.addInitPlayer(new Player("玩家4", "y", 30, 15, false));

        SceneManager.getInstance().loadGameView();
    }

    @FXML
    void createAction(){
        SceneManager.getInstance().openCreatePlayerView();
    }

}
