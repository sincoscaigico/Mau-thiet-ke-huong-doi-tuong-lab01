/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.ou.quizapp_mssv;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author admin
 */
public class Quizapp_mssv extends Application{
    
    private ThemeFactory currTheme;
    private ThemeType currentThemeType = ThemeType.DEFAULT_THEME;
    private Stage mainStage;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {  
        DatabaseIniti.initDB();
        
        this.mainStage = stage;
        currTheme = ThemeFactoryProducer.getFactory(currentThemeType);
        showHome();
    }

    private void showHome() {
        Label title = new Label("QUIZAPP - MSSV.");
        title.setStyle(currTheme.getTitleStyle());
        
        Button btnQuestion = new Button("Quản lý câu hỏi");
        btnQuestion.setPrefWidth(250);
        btnQuestion.setStyle(currTheme.getButtonStyle());
        
        btnQuestion.setOnAction(e -> MyAlert.getInstance()
                .showMessage("Đây là chức năng quản lý câu hỏi"));
        
        Button btnPractice = new Button("Luyện tập");
        btnPractice.setPrefWidth(250);
        btnPractice.setStyle(currTheme.getButtonStyle());
        
        btnPractice.setOnAction(e -> MyAlert.getInstance()
                .showMessage("Đây là chức năng luyện tập"));
        
        Button btnExam = new Button("Luyện thi");
        btnExam.setPrefWidth(250);
        btnExam.setOnAction(e -> MyAlert.getInstance()
                .showMessage("Đây là chức năng luyện thi"));
        btnExam.setStyle(currTheme.getButtonStyle());
        
        ComboBox<ThemeType> cbTheme = new ComboBox<>();
        cbTheme.getItems().addAll(ThemeType.DEFAULT_THEME, 
                ThemeType.DARK_THEME, ThemeType.LIGHT_THEME);
        
        cbTheme.setValue(currentThemeType);
        cbTheme.setPrefWidth(250);
        cbTheme.setOnAction(e->{
            currentThemeType = cbTheme.getValue();   
            currTheme = ThemeFactoryProducer.getFactory(currentThemeType);
            showHome();
        });
        
        
        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);
        root.setStyle(currTheme.getBackgroundStyle());
        root.getChildren().addAll(title, btnQuestion, 
                btnPractice, btnExam, cbTheme);
        
        Scene scene = new Scene(root, 640, 480);
        this.mainStage.setScene(scene);
        this.mainStage.show();
    }
}
