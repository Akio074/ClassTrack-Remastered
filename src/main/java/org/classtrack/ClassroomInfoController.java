package org.classtrack;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;

import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;
import java.util.ResourceBundle;

public class ClassroomInfoController implements Initializable {
    StaffMember currentUser=StaffLogin.getStaff();
//    Classroom Info
    Classroom classroom=ClassInfo.getClassroom();
    @FXML
    private Circle ProfileLogo;

    //  Navigation Bar Functions
    @FXML
    private HBox NavigationBar;

    @FXML
    private Button Classes;

    @FXML
    void homeButton(ActionEvent event) {
        NaviBar.home(event);
    }

    @FXML
    void classesButton(ActionEvent event) {
        NaviBar.classes(event);
    }

    @FXML
    void scheduleButton(ActionEvent event) {
        NaviBar.schedule(event);
    }

    @FXML
    void profileButton(ActionEvent event) {
        NaviBar.profile(event);
    }



//Class Information
    @FXML
    private Label IDShape;

    @FXML
    private Label Cid;

    @FXML
    private Label Ctype;

    @FXML
    private Label Cstatus;

    @FXML
    private Label Clocation;

    @FXML
    private Label Ccapacity;

    @FXML
    private Label Cfacilities;

    @FXML
    private Label Cdescritption;

    @FXML
    void GoToClassesPage(ActionEvent event) {
        try{
            Parent root= FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("Classes.fxml")));
            Stage stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
            Scene scene=new Scene(root);
            stage.setScene(scene);
            stage.show();
        }catch (IOException sceneException){
            sceneException.printStackTrace();
        }
    }

    @FXML
    void ReserveClassroom(ActionEvent event) {
        try{
            Parent root= FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("ClassroomReserve.fxml")));
            Stage stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
            Scene scene=new Scene(root);
            stage.setScene(scene);
            stage.show();
        }catch (IOException sceneException){
            sceneException.printStackTrace();
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ProfileLogo.setFill(new ImagePattern(NaviBar.NavibarInitialize(currentUser,NavigationBar)));
        Classes.getStyleClass().add("CurrentPage");
        IDShape.setText(classroom.cid);
        Cid.setText(classroom.cid);
        Ctype.setText(classroom.type);
        try {
            if(Classroom.classStatus(classroom.cid, LocalDate.now(), LocalTime.now())) {
                Cstatus.setText("Free");
            }else {
                Cstatus.setText("Occupied");
                IDShape.setStyle("-fx-background-color: red;");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        Clocation.setText(classroom.loc);
        Ccapacity.setText(String.valueOf(classroom.capacity));
        Cfacilities.setText(classroom.fac);
        Cdescritption.setText(classroom.des);
    }
}
