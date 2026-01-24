package org.classtrack;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

class PsqlConnection{
    static String url="jdbc:postgresql://localhost:5432/classtrack";
    static String user="classtrack";
    static String passwd="Classtrack@55";
    protected static Connection conn;

    static {
        try {
            conn = DriverManager.getConnection(url, user, passwd);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

class StaffLogin{
    protected static StaffMember staff;

    public static StaffMember getStaff() {
        return staff;
    }

    public static void setStaff(StaffMember SetStaff) throws SQLException {
        StaffLogin.staff = SetStaff;
    }

    public static void logout(ActionEvent event){
        StaffLogin.staff=null;
        try{
            Parent root= FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("Login.fxml")));
            Stage stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
            Scene scene=new Scene(root);
            stage.setScene(scene);
            stage.show();
        }catch (IOException sceneException){
            sceneException.printStackTrace();
        }
    }
}

class StaffInfo{
    protected static StaffMember staff;

    public static StaffMember getStaff() {
        return staff;
    }

    public static void setStaff(StaffMember SetStaff) {
        StaffInfo.staff = SetStaff;
    }
}

class ClassInfo{
    protected static Classroom classroom;

    public static Classroom getClassroom(){ return classroom;}

    public static void setClassroom(Classroom c){
        classroom=c;
    }
}

class DptInfo{
    protected static Departments department;

    public static Departments getClassroom(){ return department;}

    public static void setClassroom(Departments d){
        department=d;
    }
}

class NaviBar{
    static Image ProfileLogoImage= new Image(Objects.requireNonNull(NaviBar.class.getResource("/org/classtrack/Images/Profilepic.png")).toExternalForm());
    public static Image NavibarInitialize(StaffMember s, HBox NavigationBar) {
        Button ManageButton=new Button("Manage");
        ManageButton.getStyleClass().add("NavigationButton");
        ManageButton.setOnAction(NaviBar::manage);
        ManageButton.setTextFill(Color.WHITE);
        ManageButton.setFont(Font.font(30));
        ManageButton.setPrefWidth(182);
        ManageButton.setPrefHeight(82);
        Image ProfileLogoImage = new Image(Objects.requireNonNull(NaviBar.class.getResource("/org/classtrack/Images/Profilepic.png")).toExternalForm());
        if (s.role.equals("Admin")) {
            Separator sep=new Separator(Orientation.VERTICAL);
            sep.setPadding(new Insets(15,0,15,0));
            NavigationBar.getChildren().add(NavigationBar.getChildren().size()-2,sep);
            NavigationBar.getChildren().add(NavigationBar.getChildren().size()-2,ManageButton);
        }
        return ProfileLogoImage;
    }
    public static void home(ActionEvent event){
        try{
            Parent root= FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("Home.fxml")));
            Stage stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
            Scene scene=new Scene(root);
            stage.setScene(scene);
            stage.show();
        }catch (IOException sceneException){
            sceneException.printStackTrace();
        }
    }
    public static void manage(ActionEvent event){
        try{
            Parent root= FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("Manage.fxml")));
            Stage stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
            Scene scene=new Scene(root);
            stage.setScene(scene);
            stage.show();
        }catch (IOException sceneException){
            sceneException.printStackTrace();
        }
    }

    public static void classes(ActionEvent event){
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
    public static void schedule(ActionEvent event){
        try{
            Parent root= FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("Schedule.fxml")));
            Stage stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
            Scene scene=new Scene(root);
            stage.setScene(scene);
            stage.show();
        }catch (IOException sceneException){
            sceneException.printStackTrace();
        }
    }
    public static void profile(ActionEvent event){
        try{
            Parent root= FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("Profile.fxml")));
            Stage stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
            Scene scene=new Scene(root);
            stage.setScene(scene);
            stage.show();
        }catch (IOException sceneException){
            sceneException.printStackTrace();
        }
    }
}

class DateAndTime{
    LocalDateTime DnT =LocalDateTime.now();
    public String getDnT(String reqtime){
        if (reqtime.equals("today")) {
            return DnT.format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        } else if (reqtime.equals("currentTime")) {
            return DnT.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        }
        return null;
    }

    public static VBox getClock(){
        Label Today = new Label();
        Today.setTextFill(Color.WHITE);
        Today.setFont(Font.font(20));

        Label Time = new Label();
        Time.setTextFill(Color.WHITE);
        Time.setFont(Font.font(20));

        DateTimeFormatter DTFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDateTime today = LocalDateTime.now();
        Today.setText(today.getDayOfWeek() + "\t" + today.format(DTFormat));

        Timeline refresh = new Timeline(new KeyFrame(Duration.seconds(1), event -> Time.setText(LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss a")))));
        refresh.setCycleCount(Timeline.INDEFINITE);
        refresh.play();

        VBox Clock = new VBox(Today, Time);
        Clock.getStyleClass().add("Clock");
        return Clock;
    }
}

//All Basic Functions Will Be Here
public class Config {
    private static String previousPage;
    static Label getLabel(String lab){
        Label l=new Label(lab);
        l.setLayoutX(181);
        l.setPadding(new Insets(30));
        l.getStyleClass().add("ClassesLabels");
        l.setTextFill(Color.WHITE);
        l.setFont(Font.font(25));
        return l;
    }

    static void setPage(String pageName){
        previousPage=pageName;
    }

    static String getPrevPage(){
        return previousPage;
    }
}