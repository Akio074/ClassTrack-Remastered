package org.classtrack;

import javafx.fxml.Initializable;

import org.classtrack.DateAndTime;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.shape.Circle;

public class DeleteTimeTableController implements Initializable {

    //User Login
    StaffMember currentUser=StaffLogin.getStaff();

    //    Date and Time
    DateAndTime DnT=new DateAndTime();

    @FXML
    private Button BackButton;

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
    private ComboBox<String > UClassroomid;

    @FXML
    private TextField UTimeTableEndTime;

    @FXML
    private TextField UTimeTableStartTime;

    @FXML
    private TextField UTimeTableSubject;

    @FXML
    private ComboBox<String > UDay;

    @FXML
    private Label WindowTitle;

    @FXML
    void DeleteTimeTable(ActionEvent event) {

    }

    @FXML
    void GoToManagePage(ActionEvent event) {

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

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            UClassroomid.getItems().addAll(Arrays.toString(Classroom.classQuery()));
            UDay.getItems().addAll("Monday","Tuesday","Wednesday","Thursday","Friday","Saturday");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        UTimeTableStartTime.setText(LocalTime.parse(DnT.getDnT("currentTime")).format(DateTimeFormatter.ofPattern("hh:mm a")));
        UTimeTableEndTime.setText(LocalTime.parse(DnT.getDnT("currentTime")).plusHours(1).format(DateTimeFormatter.ofPattern("hh:mm a")));
    }
}
