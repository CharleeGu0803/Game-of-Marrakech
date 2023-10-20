package comp1110.ass2.controller.Dialog;
/*
*@author: Jiaxin Xiao
*/
import comp1110.ass2.manager.GameManager;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class GameStateController {
    @FXML
    TextArea stateText;

    public void initialize() {

        stateText.setEditable(false);

        StringBuilder gameState = GameManager.getGameState();

        if (gameState!=null){

            stateText.setText(gameState.toString());

        }


    }
}
