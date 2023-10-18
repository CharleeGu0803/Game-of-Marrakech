package comp1110.ass2.scene;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;
/*
*@author: Jiaxin Xiao
*/
public class IndexScene {
    public static void load(Stage stage){

        //Loading Style Files加载样式文件
        Parent root;
        try {
            root = FXMLLoader.load(Objects.requireNonNull(IndexScene.class.getResource("/style/index.fxml")));
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
