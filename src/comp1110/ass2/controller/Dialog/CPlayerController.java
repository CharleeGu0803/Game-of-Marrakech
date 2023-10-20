package comp1110.ass2.controller.Dialog;
/*
*@author: Jiaxin Xiao
*/
import comp1110.ass2.constant.InitPlayer;
import comp1110.ass2.entity.Player;
import comp1110.ass2.manager.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;

import java.util.List;

public class CPlayerController {
    @FXML
    RadioButton p1isStart,p1isRobot;
    @FXML
    TextField p1Name,p1Dirham,p1Rug;

    @FXML
    RadioButton p2isStart,p2isRobot;
    @FXML
    TextField p2Name,p2Dirham,p2Rug;

    @FXML
    RadioButton p3isStart,p3isRobot;
    @FXML
    TextField p3Name,p3Dirham,p3Rug;

    @FXML
    RadioButton p4isStart,p4isRobot;
    @FXML
    TextField p4Name,p4Dirham,p4Rug;


    @FXML
    void startGame(){


        if (p1isStart.isSelected()){
            InitPlayer.addInitPlayer(new Player(p1Name.getText(),"c",Integer.parseInt(p1Dirham.getText()),Integer.parseInt(p1Rug.getText()),p1isRobot.isSelected()));
        }
        if (p2isStart.isSelected()){
            InitPlayer.addInitPlayer(new Player(p2Name.getText(),"p",Integer.parseInt(p2Dirham.getText()),Integer.parseInt(p2Rug.getText()),p2isRobot.isSelected()));
        }
        if (p3isStart.isSelected()){
            InitPlayer.addInitPlayer(new Player(p3Name.getText(),"r",Integer.parseInt(p3Dirham.getText()),Integer.parseInt(p3Rug.getText()),p3isRobot.isSelected()));
        }
        if (p4isStart.isSelected()){
            InitPlayer.addInitPlayer(new Player(p4Name.getText(),"y",Integer.parseInt(p4Dirham.getText()),Integer.parseInt(p4Rug.getText()),p4isRobot.isSelected()));
        }


        List<Player> initPlayerList = InitPlayer.getInitPlayerList();

        if (initPlayerList.size()<2){

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("False");
            alert.setHeaderText(null);
            alert.setContentText("There are at least two players");//至少有两位玩家
            alert.show();
        }else {
            SceneManager.getInstance().closeCreatePlayerView();
            SceneManager.getInstance().loadGameView();
        }
    }
}
