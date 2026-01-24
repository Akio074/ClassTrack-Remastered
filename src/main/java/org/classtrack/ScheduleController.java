package org.classtrack;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;

import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

public class ScheduleController implements Initializable {


    //    User Login
    StaffMember currentUser = StaffLogin.getStaff();

    //    Navigation Bar
    @FXML
    private HBox NavigationBar;

    @FXML
    private Button ScheduleBtn;

    @FXML
    private Circle ProfileLogo;

    //    Content
    @FXML
    private VBox Content;

    @FXML
    private Button DateScheduleBtn;

    @FXML
    private Button TimetableBtn;

    //  Navigation Bar Functions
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

    //    Initialize Function
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ProfileLogo.setFill(new ImagePattern(NaviBar.NavibarInitialize(currentUser, NavigationBar)));
        ScheduleBtn.getStyleClass().add("CurrentPage");
        Content.getChildren().clear();
        DateScheduleBtn.fire();
    }

    @FXML
    public void dateSch() {
        Content.getChildren().clear();
        TimetableBtn.getStyleClass().remove("CurrentPage");
        DateScheduleBtn.getStyleClass().add("CurrentPage");
        Content.setAlignment(Pos.TOP_CENTER);
        Content.setPadding(new Insets(70));

        //Clock
       Content.getChildren().add(DateAndTime.getClock());

        //Header
        Label Header = new Label();
        Header.setFont(Font.font(30));
        Header.setTextFill(Color.WHITE);
        Content.getChildren().add(Header);

        //DatePick HBox
        HBox DatePick = new HBox(30);
        DatePick.setAlignment(Pos.CENTER);
        DatePick.setPadding(new Insets(30));
        //pickADate Label
        Label pickADate = new Label("Pick a Date:");
        pickADate.setFont(Font.font(30));
        pickADate.setTextFill(Color.WHITE);
        //date DatePicker
        DatePicker date = new DatePicker();
        date.setPromptText("DD/MM/YYYY");
        date.setEditable(false);
        //Go Button
        Button go = new Button("Go");
        go.getStyleClass().add("GreenButtons");
        go.setFont(Font.font(20));
        go.setOnAction(event -> goFunction(Header, date));
        //Adding to Content
        DatePick.getChildren().addAll(pickADate, date, go);
        Content.getChildren().add(DatePick);

        //Adding Default Table
        if (!(Content.getChildren().get(Content.getChildren().size() - 1) instanceof TableView)) {
            date.setValue(LocalDate.now());
            goFunction(Header, date);
        }
    }

    public void goFunction(Label Header, DatePicker date) {
        {
            try {
                if (Content.getChildren().get(Content.getChildren().size() - 1) instanceof TableView) {
                    Content.getChildren().remove(Content.getChildren().size() - 1);
                }
                if (date.getValue().isEqual(LocalDate.now())) {
                    Header.setText("Today's Schedule");
                } else {
                    Header.setText("Schedule of " + date.getValue());
                }
                Content.getChildren().add(Schedule.getSchTable(currentUser.staff_id, date.getValue()));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
    @FXML
    public void timeTable() throws SQLException {
        Content.getChildren().clear();
        DateScheduleBtn.getStyleClass().remove("CurrentPage");
        TimetableBtn.getStyleClass().add("CurrentPage");
        Content.getChildren().add(DateAndTime.getClock());
        Content.getChildren().add(TimeTable.getTimeTable(currentUser.staff_id));
    }
}
