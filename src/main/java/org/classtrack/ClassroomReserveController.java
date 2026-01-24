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
import javafx.scene.control.DatePicker;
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
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Objects;
import java.util.ResourceBundle;

public class ClassroomReserveController implements Initializable {
    //    User Login
    StaffMember currentUser=StaffLogin.getStaff();
    //    Classroom Info
    Classroom classroom=ClassInfo.getClassroom();
//    Date and Time
    DateAndTime DnT=new DateAndTime();
    @FXML
    private Button Classes;

    @FXML
    private Label IDShape;

    @FXML
    private HBox NavigationBar;

    @FXML
    private Circle ProfileLogo;

    @FXML
    private TextField SEtime;

    @FXML
    private TextField SStime;

    @FXML
    private TextField Sclass;

    @FXML
    private DatePicker Sdate;

    @FXML
    private TextField Sdescritption;

    @FXML
    private TextField Sdivision;

    @FXML
    private TextField Ssubject;

    @FXML
    private TextField Sstaffid;

    @FXML
    private Label RStatus;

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

    @FXML
    void GoToClassesPage(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("ClassroomInformation.fxml")));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException sceneException) {
            sceneException.printStackTrace();
        }
    }

    @FXML
    void ReserveClassroom(ActionEvent event) throws SQLException {

        if(Sstaffid.getText().isEmpty()){
            settingRstatus("Staff ID is Empty!!",0);
            Sstaffid.getStyleClass().add("RedField");
            return;
        }
        if(Sdate.getValue().isBefore(LocalDate.now())){
            settingRstatus("Date can't previous date!!",0);
            Sdate.getStyleClass().add("RedField");
            return;
        }
        if(Sdate.getValue()==null){
            settingRstatus("Date can't previous date!!",0);
            Sdate.getStyleClass().add("RedField");
            return;
        }
        String end24Hr="",start24Hr="";
        try {
            LocalTime Start12Hr = LocalTime.parse(SStime.getText(), DateTimeFormatter.ofPattern("hh:mm a"));
            start24Hr = Start12Hr.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        }catch (DateTimeParseException e){
            settingRstatus("Start Time format Invalid!!",0);
            return;
        }
        try{
            LocalTime End12Hr = LocalTime.parse(SEtime.getText(), DateTimeFormatter.ofPattern("hh:mm a"));
            end24Hr = End12Hr.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        }catch (DateTimeParseException e){
            settingRstatus("End Time Format Invalid!!",0);
            return;
        }
        if (start24Hr.isEmpty()){
            settingRstatus("Start Time is Empty!!",0);
            SStime.getStyleClass().add("RedField");
            return;
        }
        if (end24Hr.isEmpty()){
            settingRstatus("End Time is Empty!!",0);
            SEtime.getStyleClass().add("RedField");
            return;
        }
        if(Sdate.getValue().isEqual(LocalDate.now())) {
            if (LocalTime.parse(start24Hr).plusMinutes(5).isBefore(LocalTime.now())) {
                settingRstatus("Start Time can't be before Current Time", 0);
                SStime.getStyleClass().add("RedField");
                return;
            }
            if (LocalTime.parse(end24Hr).plusMinutes(5).isBefore(LocalTime.now())) {
                settingRstatus("End Time can't be before Current Time", 0);
                SEtime.getStyleClass().add("RedField");
                return;
            }
        }
        if(LocalTime.parse(end24Hr).plusMinutes(5).isBefore(LocalTime.parse(start24Hr))){
            settingRstatus("End Time can't be before Start Time",0);
            SEtime.getStyleClass().add("RedField");
            return;
        }
        if (Sclass.getText().isEmpty()){
            settingRstatus("Class is Empty!!",0);
            Sclass.getStyleClass().add("RedField");
            return;
        }
        if (Sdivision.getText().isEmpty()){
            settingRstatus("Division is Empty!!",0);
            Sdivision.getStyleClass().add("RedField");
            return;
        }
        if (Ssubject.getText().isEmpty()){
            settingRstatus("Subject is Empty!!",0);
            Ssubject.getStyleClass().add("RedField");
            return;
        }
        if(!Classroom.classStatus(classroom.cid,Sdate.getValue(),LocalTime.parse(start24Hr))){
            settingRstatus("Classroom is Occupied at Given Time!!",0);
            return;
        }
        if(Classroom.classReserve(classroom.cid, Sstaffid.getText(),Sdate.getValue(),start24Hr,end24Hr,Ssubject.getText(),Sdescritption.getText(),Sdivision.getText(),Sclass.getText())){
            RStatus.setTextFill(Color.LIME);
            settingRstatus("Reservation Successful!!",1);
        }else {
            settingRstatus("Reservation Failed!!",0);
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ProfileLogo.setFill(new ImagePattern(NaviBar.NavibarInitialize(currentUser,NavigationBar)));
        Classes.getStyleClass().add("CurrentPage");
        IDShape.setText(classroom.cid);
        Sstaffid.setText(currentUser.staff_id);
        Sdate.setValue(LocalDate.now());
        SStime.setText(LocalTime.parse(DnT.getDnT("currentTime")).format(DateTimeFormatter.ofPattern("hh:mm a")));
        SEtime.setText(LocalTime.parse(DnT.getDnT("currentTime")).plusHours(1).format(DateTimeFormatter.ofPattern("hh:mm a")));
    }

    void settingRstatus(String s,int i){
        if(i==1){
            RStatus.setTextFill(Color.LIME);
        }else {
            RStatus.setTextFill(Color.RED);
        }
        RStatus.setText(s);
        PauseTransition showmsg=new PauseTransition(Duration.seconds(5));
        showmsg.setOnFinished(event -> RStatus.setText(null));
        showmsg.play();
    }
}
