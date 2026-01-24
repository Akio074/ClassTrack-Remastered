package org.classtrack;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.scene.shape.StrokeType;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Objects;
import java.util.ResourceBundle;

public class ProfileController implements Initializable{
    //User Login
    StaffMember currentUser=StaffLogin.getStaff();

    @FXML
    private Circle ProfileLogo;

    @FXML
    private Button Profile;

    //Content Section
    @FXML
    private VBox Content;

    @FXML
    private HBox NavigationBar;

//    NaviBar Buttons
    @FXML
    private Button Overview;



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ProfileLogo.setFill(new ImagePattern(NaviBar.NavibarInitialize(currentUser,NavigationBar)));
        Overview.fire();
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
    public void overview() throws SQLException {
        Content.getChildren().clear();
        currentUser=StaffMember.getStaffInfo(currentUser.staff_id);
        Label titleName=new Label(currentUser.name);
        titleName.setFont(Font.font(68));
        titleName.setTextFill(Color.WHITE);
        titleName.setStyle("-fx-font-weight: bold; -fx-font-style: italic;");
        titleName.setPrefWidth(468);
        titleName.setPrefHeight(127);
        titleName.setLayoutX(505);
        titleName.setLayoutY(22);
        titleName.setAlignment(Pos.CENTER);
        titleName.setBackground(Background.fill(Color. rgb(24, 23, 23)));
        Separator sep=new Separator(Orientation.HORIZONTAL);
        sep.setPrefWidth(1450);
        sep.setLayoutX(14);
        sep.setLayoutY(82);
        sep.toBack();
        Circle ProfilePic=new Circle(75);
        ProfilePic.setLayoutX(313);
        ProfilePic.setLayoutY(83);
        ProfilePic.setSmooth(true);
        ProfilePic.setStroke(Color.WHITE);
        ProfilePic.setStrokeWidth(10);
        ProfilePic.setStrokeType(StrokeType.CENTERED);
        ProfilePic.setFill(new ImagePattern(NaviBar.ProfileLogoImage));
        AnchorPane header=new AnchorPane(sep,ProfilePic,titleName);
        Content.getChildren().add(header);
        VBox info=new VBox(30);
        info.setAlignment(Pos.CENTER);
        info.setStyle("-fx-border-color:white;-fx-border-radius:25;-fx-background-radius:25; -fx-padding: 30;");
        info.getChildren().addAll(getInfoHBox("Staff ID :",currentUser.staff_id),getInfoHBox("Name :", currentUser.name),getInfoHBox("Role :", String.valueOf(currentUser.role)));
        info.getChildren().addAll(getInfoHBox("Date of Birth :", String.valueOf(currentUser.date_of_birth)));
        info.getChildren().addAll(getInfoHBox("Mail :",currentUser.mail),getInfoHBox("Contact :",currentUser.contact));
        Button DetailsButton=new Button("Show More");
        DetailsButton.getStyleClass().add("GreenButtons");
        DetailsButton.setFont(Font.font(30));
        DetailsButton.setOnAction(event -> getDetails(event,info));
        info.getChildren().add(DetailsButton);
        Content.getChildren().add(info);
    }

    void getDetails(ActionEvent event,VBox info){
        String gen;
        switch (currentUser.gender){
            case "m": gen="Male";
                break;
            case "f": gen="Female";
            break;
            case "o": gen="Others";
            break;
            default: gen="Data not Found";
        }
        info.getChildren().add(3,getInfoHBox("Gender :",gen));
        info.getChildren().add(6,getInfoHBox("Address :",currentUser.address));
        info.getChildren().add(7,getInfoHBox("Education :",currentUser.education));
        info.getChildren().add(8,getInfoHBox("Date of Joining :", String.valueOf(currentUser.date_joined)));
        info.getChildren().add(9,getInfoHBox("Salary :", String.valueOf(currentUser.salary)));
        Button b= (Button) event.getSource();
        b.setText("Show Less");
        b.setOnAction(event1 -> hideDetails(event1,info));
    }

    void hideDetails(ActionEvent event,VBox info){
        info.getChildren().remove(3);
        info.getChildren().remove(5,9);
        Button b=(Button) event.getSource();
        b.setText("Show More");
        b.setOnAction(event1 -> getDetails(event1,info));
    }

    @FXML
    public void updateInfo(ActionEvent event){
        StaffInfo.setStaff(currentUser);
        try {
            Config.setPage("Profile");
            Parent root = FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("UpdateStaffMember.fxml")));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException sceneException) {
            throw new RuntimeException(sceneException);
        }
    }

    HBox getInfoHBox(String Ititle,String Ivalue){
        return new HBox(getInfoLabel(Ititle),getInfoLabel(Ivalue));
    }

    Label getInfoLabel(String inp){
        Label l=new Label(inp);
        l.setPrefHeight(86);
        l.setPrefWidth(460);
        l.setFont(Font.font(34));
        l.setAlignment(Pos.CENTER);
        l.setTextFill(Color.WHITE);
        return l;
    }

    @FXML
    public void logout(ActionEvent event){
        currentUser=null;
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("Login.fxml")));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException sceneException) {
            throw new RuntimeException(sceneException);
        }
    }
}
