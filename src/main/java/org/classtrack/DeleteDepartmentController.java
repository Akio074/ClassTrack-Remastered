package org.classtrack;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.Objects;
import java.util.ResourceBundle;

public class DeleteDepartmentController implements Initializable {

    //User Login
    StaffMember currentUser=StaffLogin.getStaff();

    //Setting Department
    Departments dpt=DptInfo.getClassroom();


    
    @FXML
    private Button BackButton;

    @FXML
    private ImageView ClassTrackLogo;

    @FXML
    private Button Classes;

    @FXML
    private AnchorPane Content;

    @FXML
    private Button DeleteButton;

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
    private TextField UDptId;

    @FXML
    private TextField UDptName;

    @FXML
    private Label WindowTitle;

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

    void settingRstatus(String s,int i){
        if(i==1){
            RStatus.setTextFill(Color.LIME);
        }
        RStatus.setText(s);
        PauseTransition showmsg=new PauseTransition(Duration.seconds(5));
        showmsg.setOnFinished(event -> RStatus.setText(null));
        showmsg.play();
    }

    @FXML
    void DeleteDepartment(ActionEvent event) throws SQLException {
        if (UDptId.getText().isEmpty()) {
            settingRstatus("Department Id can't be Empty!!", 0);
            return;
        }
        if (Departments.deleteDepartment(dpt.Dpt_id)) {
            settingRstatus("Department Deletion Successful", 1);
        } else {
            settingRstatus("Department Deletion Failed", 0);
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


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ProfileLogo.setFill(new ImagePattern(NaviBar.NavibarInitialize(currentUser,NavigationBar)));
    }
}
