package comp1110.ass2.controller;
/*
*@author: Jiaxin Xiao
*/
import comp1110.ass2.constant.InitPlayer;
import comp1110.ass2.entity.Player;
import comp1110.ass2.manager.SceneManager;
import javafx.fxml.FXML;

public class IndexController {

    @FXML
    void newGameAction(){
        InitPlayer.addInitPlayer(new Player("Player 1", "c", 30, 15, false));
        InitPlayer.addInitPlayer(new Player("Player 2", "p", 30, 15, false));
        InitPlayer.addInitPlayer(new Player("Player 3", "r", 30, 15, false));
        InitPlayer.addInitPlayer(new Player("Player 4", "y", 30, 15, false));

        SceneManager.getInstance().loadGameView();
    }

    @FXML
    void createAction(){
        SceneManager.getInstance().openCreatePlayerView();
    }

}
