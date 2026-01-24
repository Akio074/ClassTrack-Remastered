package org.classtrack;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Background;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.util.Duration;

import java.net.URL;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

import static org.classtrack.PsqlConnection.conn;

public class HomeController implements Initializable {
    //User Login
    StaffMember currentUser=StaffLogin.getStaff();

    @FXML
    private Circle ProfileLogo;

    @FXML
    private HBox NavigationBar;

    @FXML
    private VBox Content;

    @FXML
    private Label WelcomeMSG;

    @FXML
    private Button HomeBookClass;

    @FXML
    private Button HomeProfile;

    @FXML
    private Button HomeTSchedule;

    @FXML
    private Button HomeWeekSchedule;

    @FXML
    private Button Home;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ProfileLogo.setFill(new ImagePattern(NaviBar.NavibarInitialize(currentUser,NavigationBar)));
        switch (currentUser.gender){
            case "m": WelcomeMSG.setText("Welcome\nMr. " + currentUser.name);
            break;
            case "f": WelcomeMSG.setText("Welcome\nMrs. "+ currentUser.name);
            break;
            case "o": WelcomeMSG.setText("Welcome\n"+currentUser.name);
            break;
            default: WelcomeMSG.setText("Error finding User Information!!");
                     WelcomeMSG.setTextFill(Color.RED);
        }
        HomeTSchedule.setText("See Today's\nSchedule");
        HomeProfile.setText("Go to \nProfile");
        HomeWeekSchedule.setText("See Your \nEntire Week");
        HomeBookClass.setText("Book a \nClassroom");
        Home.getStyleClass().add("CurrentPage");
    }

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

    @FXML
    void hSchedule() throws SQLException {
        Content.getChildren().clear();
        HomeTSchedule.getStyleClass().add("CurrentPage");
        Content.setAlignment(Pos.TOP_CENTER);
        Content.setPadding(new Insets(70));
        Content.getChildren().add(DateAndTime.getClock());
        WelcomeMSG.setText("Today's Schedule");
        Content.getChildren().add(WelcomeMSG);
        Content.getChildren().add(Schedule.getSchTable(currentUser.staff_id, LocalDate.now()));
    }
}
