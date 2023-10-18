package comp1110.ass2.manager;
/*
*@author1: Jiaxin Xiao
*@author2: Jing Gu
*/
import comp1110.ass2.scene.GameScene;
import comp1110.ass2.scene.IndexScene;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class SceneManager {
    public static SceneManager instance;
    private Stage stage;

    Stage stageCreate;
    Stage stageGameState;

    public SceneManager() {
    }

    //The singleton returns the scene management class object
    //单例返回场景管理类对象
    public static SceneManager getInstance() {
        if (instance == null) {
            instance = new SceneManager();
        }
        return instance;
    }

    public void init(Stage stage){
        this.stage=stage;
        this.stage.setTitle("Marrakech Game");
        this.stage.getIcons().add(new Image("/image/logo.png"));

        this.stage.setResizable(false);

//        first entry首次进入
        loadIndexView();
    }


    //Load Home Page加载首页
    public void loadIndexView(){
        IndexScene.load(stage);
    }


    //Load Game Interface加载游戏界面
    public void loadGameView(){
        GameScene.load(stage);
    }


    //Create a player popup 创建游戏玩家弹窗
    public void openCreatePlayerView(){

        Parent root;
        try {

            stageCreate = new Stage();

            stageCreate.setResizable(false);

            root = FXMLLoader.load(Objects.requireNonNull(SceneManager.class.getResource("/style/createPlayer.fxml")));
            Scene scene = new Scene(root);

            stageCreate.setScene(scene);
            stageCreate.initOwner(stage);
            stageCreate.initModality(Modality.WINDOW_MODAL);
            stage.centerOnScreen();
            stageCreate.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    //Disable the creating a palyer popup
    // 关闭创建游戏玩家弹窗
    public void closeCreatePlayerView(){
        stageCreate.close();
    }



    public void openGameStateView(){

        Parent root;
        try {

            stageGameState = new Stage();

            stageGameState.setResizable(false);

            root = FXMLLoader.load(Objects.requireNonNull(SceneManager.class.getResource("/style/gameState.fxml")));
            Scene scene = new Scene(root);

            stageGameState.setScene(scene);
            stageGameState.initOwner(stage);
            stageGameState.initModality(Modality.WINDOW_MODAL);
            stageGameState.centerOnScreen();
            stageGameState.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
