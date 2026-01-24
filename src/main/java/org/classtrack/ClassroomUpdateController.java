package org.classtrack;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.Objects;
import java.util.ResourceBundle;

public class ClassroomUpdateController extends Thread implements Initializable {

    //User Login
    StaffMember currentUser=StaffLogin.getStaff();

    //Classroom
    Classroom c=ClassInfo.getClassroom();

    @FXML
    private Circle ProfileLogo;

    //Navigation Bar
    @FXML
    private HBox NavigationBar;

    @FXML
    private Label IDShape;

    @FXML
    private Label RStatus;


    @FXML
    private Label WindowTitle;

    @FXML
    private TextField UClassroomcapacity;

    @FXML
    private TextField UClassroomdes;

    @FXML
    private TextField UClassroomfac;

    @FXML
    private TextField UClassroomid;

    @FXML
    private TextField UClassroomloc;

    @FXML
    private ChoiceBox<String> UClassroomtype;

    @FXML
    private Button Update;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ProfileLogo.setFill(new ImagePattern(NaviBar.NavibarInitialize(currentUser,NavigationBar)));
        UClassroomtype.getItems().clear();
        if(c==null) {
            WindowTitle.setText("Create New Establishment");
            Update.setText("Create");
            try {
                UClassroomtype.getItems().addAll(Establishments.getType());
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            try {
                UClassroomtype.setValue(Establishments.getType().get(0));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            Timeline EstTyperefresh=new Timeline(new KeyFrame(Duration.seconds(1), event -> IDShape.setText(UClassroomtype.getValue())));
            EstTyperefresh.setCycleCount(Timeline.INDEFINITE);
            EstTyperefresh.play();

            Update.setOnAction(event ->createClassroom());
        }else {
            WindowTitle.setText("Update  Establishment's  Information");
            UClassroomid.setText(c.cid);
            try {
                UClassroomtype.getItems().addAll(Establishments.getType());
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            UClassroomtype.setValue(c.type);
            Timeline EstTyperefresh=new Timeline(new KeyFrame(Duration.seconds(1), event -> IDShape.setText(UClassroomtype.getValue())));
            EstTyperefresh.setCycleCount(Timeline.INDEFINITE);
            EstTyperefresh.play();
            UClassroomloc.setText(c.loc);
            UClassroomfac.setText(c.fac);
            UClassroomcapacity.setText(String.valueOf(c.capacity));
            UClassroomdes.setText(c.des);
            Update.setText("Update");
            Update.setOnAction(event ->updateClassroom());
        }
    }

    @FXML
    void homeButton(ActionEvent event) {NaviBar.home(event); }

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

    boolean checkInput(){
        if(UClassroomid.getText().isEmpty()){
            settingRstatus("Establishment ID is Empty!!",0);
            UClassroomid.getStyleClass().add("RedField");
            return true;
        }
        if (UClassroomloc.getText().isEmpty()){
            settingRstatus("Establishment Location is Empty!!",0);
            UClassroomloc.getStyleClass().add("RedField");
            return true;
        }
        if (UClassroomcapacity.getText().isEmpty()){
            settingRstatus("Establishment Capacity is Empty!!",0);
            UClassroomcapacity.getStyleClass().add("RedField");
            return true;
        }
        try{
            Long.parseLong(UClassroomcapacity.getText());
        }catch (Exception e){
            settingRstatus("Capacity needs to be a Number!!",0);
            UClassroomcapacity.getStyleClass().add("RedField");
            return true;
        }
        return false;
    }
    void updateClassroom(){
        if(checkInput()){
            return;
        }
        boolean status=false;
        try{
            status=Classroom.updateClassroom(c.cid, UClassroomid.getText(), UClassroomtype.getValue(), UClassroomfac.getText(), UClassroomloc.getText(), UClassroomdes.getText(), Long.parseLong(UClassroomcapacity.getText()));
        } catch (SQLException e) {
            settingRstatus("SomeThing went Wrong!!",0);
        }
        if (status) {
            RStatus.setTextFill(Color.LIME);
            settingRstatus("Establishment Updated Successful!!", 1);
        } else {
            settingRstatus("Establishment Not Updated!!", 0);
        }
    }

    void createClassroom(){
        if(checkInput()){
            return;
        }
        boolean status=false;
        try{
            status=Classroom.createClassroom(UClassroomid.getText(), UClassroomtype.getValue(), UClassroomfac.getText(), UClassroomloc.getText(), UClassroomdes.getText(), Long.parseLong(UClassroomcapacity.getText()));
        } catch (SQLException e) {
            settingRstatus("SomeThing went Wrong!!",0);
        }
        if (status) {
            RStatus.setTextFill(Color.LIME);
            settingRstatus("Establishment Updated Successful!!", 1);
        } else {
            settingRstatus("Establishment Not Updated!!", 0);
        }
    }
    @FXML
    void goToManagePage(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource(Config.getPrevPage()+".fxml")));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException sceneException) {
            sceneException.printStackTrace();
        }
    }
    void settingRstatus(String s,int i){
        if(i==1){
            RStatus.setTextFill(Color.LIME);
        }
        RStatus.setText(s);
        PauseTransition showmsg=new PauseTransition(Duration.seconds(5));
        showmsg.setOnFinished(event -> RStatus.setText(null));
        showmsg.play();
    }
}
