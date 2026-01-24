package org.classtrack;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.shape.Circle;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.Objects;
import java.util.ResourceBundle;

public class DeleteClassroomController implements Initializable {

    //User Login
    StaffMember currentUser=StaffLogin.getStaff();

    //Classroom
    Classroom c=ClassInfo.getClassroom();

    @FXML
    private ImageView ClassTrackLogo;

    @FXML
    private Button Classes;

    @FXML
    private AnchorPane Content;

    @FXML
    private Button Delete;

    @FXML
    private Button Home;

    @FXML
    private Label IDShape;

    @FXML
    private HBox NavigationBar;

    @FXML
    private Button Profile;

    @FXML
    private Circle ProfileLogo;

    @FXML
    private Label RStatus;

    @FXML
    private Button Schedule;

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


    @FXML
    void DeleteClassroom(ActionEvent event) throws SQLException {
        if (UClassroomid.getText().isEmpty()) {
            settingRstatus("Classroom Id can't be Empty!!", 0);
            return;
        }
        if (Classroom.deleteClassroom(c.cid)) {
            settingRstatus("Classroom Deletion Successful", 1);
        } else {
            settingRstatus("Classroom Deletion Failed", 0);
        }
    }

    @FXML
    void GoToManagePage(ActionEvent event) {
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

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ProfileLogo.setFill(new ImagePattern(NaviBar.NavibarInitialize(currentUser,NavigationBar)));
        UClassroomid.setText(c.cid);
        UClassroomtype.getItems().clear();
        try {
            UClassroomtype.getItems().addAll(Establishments.getType());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        UClassroomtype.setValue(c.type);
        IDShape.setText(UClassroomtype.getValue());
        UClassroomloc.setText(c.loc);
        UClassroomfac.setText(c.fac);
        UClassroomcapacity.setText(String.valueOf(c.capacity));
        UClassroomdes.setText(c.des);
    }
}
