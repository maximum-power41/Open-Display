package dev.giulianomaxwell.opendisplay;

import com.github.spring.boot.javafx.SpringJavaFXApplication;
import com.github.spring.boot.javafx.stage.BorderlessStageWrapper;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OpenDisplayApplication extends SpringJavaFXApplication {

    static void main(String[] args) {
        launch(OpenDisplayApplication.class, args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        super.start(primaryStage);
        var borderlessStageWrapper = new BorderlessStageWrapper(primaryStage);
        borderlessStageWrapper.setHeader(0);
        borderlessStageWrapper.setResizeBorder(0);
        Pane pane = new Pane();
        pane.setStyle("-fx-background-color: blue");
        primaryStage.setScene(new Scene(pane));
        primaryStage.setMaximized(true);
        primaryStage.show();
    }
}
