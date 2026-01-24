package org.classtrack;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;

import java.net.URL;
import java.util.ResourceBundle;

public class ScheduleUpdateController implements Initializable {

    //User Login
    StaffMember currentUser=StaffLogin.getStaff();

    //ClassTrack Logo
    @FXML
    private ImageView ClassTrackLogo;

    @FXML
    private Circle ProfileLogo;

    //Navigation Bar
    @FXML
    private HBox NavigationBar;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ProfileLogo.setFill(new ImagePattern(NaviBar.NavibarInitialize(currentUser,NavigationBar)));
    }
}
