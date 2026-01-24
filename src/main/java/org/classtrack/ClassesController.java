package org.classtrack;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;
import java.util.ResourceBundle;

import static org.classtrack.Config.getLabel;

public class ClassesController implements Initializable {
    //User Login
    StaffMember currentUser=StaffLogin.getStaff();

    //ClassTrack Logo
    @FXML
    private ImageView ClassTrackLogo;

    @FXML
    private Circle ProfileLogo;

    @FXML
    private VBox Content;

    //Navigation Bar
    @FXML
    private HBox NavigationBar;

    @FXML
    private Button Classes;

//Side Navigation Bar
    @FXML
    private Button AllEstButton;

    @FXML
    private Button AvailableClassesButton;

    @FXML
    private Button AvailableEstButton;

    @FXML
    private Button AvailableLabButton;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Config.setPage("Classes");
        ProfileLogo.setFill(new ImagePattern(NaviBar.NavibarInitialize(currentUser,NavigationBar)));
        AvailableClassesButton.fire();
        Classes.getStyleClass().add("CurrentPage");
        AvailableClassesButton.setText("Available Classes");
        AvailableLabButton.setText("Available\nLaboratories");
        AvailableEstButton.setText("Other Available\nEstablishments");
        AllEstButton.setText("All\nEstablishments");
    }

    @FXML
    void AvailableClassesButton(ActionEvent event) throws SQLException{
        Content.getChildren().clear();
        Content.getChildren().add(getLabel("Currently Free Classrooms"));
        Content.getChildren().add(DisplayClassrooms("Classroom"));
        ManageController.setCSSNaviBars(AvailableClassesButton,AvailableLabButton,AvailableEstButton,AllEstButton);
    }
    @FXML
    void AvailableLabButton(ActionEvent event) throws SQLException{
        Content.getChildren().clear();
        Content.getChildren().add(getLabel("Currently Free Laboratories"));
        Content.getChildren().add(DisplayClassrooms("Laboratory"));
        ManageController.setCSSNaviBars(AvailableLabButton,AvailableClassesButton,AvailableEstButton,AllEstButton);
    }
    @FXML
    void AvailableEstButton(ActionEvent event) throws SQLException{
        Content.getChildren().clear();
        Content.getChildren().add(getLabel("Currently Free Other Establishments"));
        Content.getChildren().add(DisplayClassrooms("All"));
        ManageController.setCSSNaviBars(AvailableEstButton,AvailableClassesButton,AvailableLabButton,AllEstButton);
    }
    @FXML
    void AllEstButton(ActionEvent event) throws SQLException {
        Content.getChildren().clear();
        Content.getChildren().add(getLabel("All Establishments"));
        Content.getChildren().add(DisplayClassrooms());
        ManageController.setCSSNaviBars(AllEstButton,AvailableClassesButton,AvailableLabButton,AvailableEstButton);
    }

    @FXML
    void homeButton(ActionEvent event) {
        NaviBar.home(event);
    }

    @FXML
    void manageButton(ActionEvent event) {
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

    static VBox DisplayClassrooms(String category) throws SQLException {
        VBox vBox=new VBox();
        vBox.getStyleClass().add("ClassContainers");
        vBox.setPadding(new Insets(20));
        Classroom[] classesArray=Classroom.classQuery();
        vBox.getChildren().clear();
        HBox ClassesRow=new HBox(10);
        ClassesRow.setSpacing(20);
        int i=0;
        if(category.equals("All")){
            for (Classroom c : classesArray) {
                if (Classroom.classStatus(c.cid, LocalDate.now(), LocalTime.now()) && !(c.type.equals("Classroom")) && !(c.type.equals("Laboratory"))) {
                    Button classBtn = Classroom.getClassButton(c);
                    ClassesRow.getChildren().add(classBtn);
                    i++;
                    if (i % 10 == 0 || i == classesArray.length) {
                        vBox.getChildren().add(ClassesRow);
                        ClassesRow = new HBox(10);
                    }
                }
            }
            if(!ClassesRow.getChildren().isEmpty()) {
                vBox.getChildren().add(ClassesRow);
            }
        }else {
            for (Classroom c : classesArray) {
                if (c.type.equals(category) && Classroom.classStatus(c.cid, LocalDate.now(), LocalTime.now())) {
                    Button classBtn = Classroom.getClassButton(c);
                    ClassesRow.getChildren().add(classBtn);
                    i++;
                    if (i % 10 == 0 || i == classesArray.length) {
                        vBox.getChildren().add(ClassesRow);
                        ClassesRow = new HBox(10);
                    }
                }
            }
            if(!ClassesRow.getChildren().isEmpty()) {
                vBox.getChildren().add(ClassesRow);
            }
        }
        if(vBox.getChildren().isEmpty()){
            Label emptyMsg=new Label("No Establishment fits this category");
            emptyMsg.setPadding(new Insets(30));
            emptyMsg.setTextFill(Color.RED);
            emptyMsg.setFont(new Font(25));
            vBox.getChildren().add(emptyMsg);
            vBox.setAlignment(Pos.TOP_CENTER);
        }
        return vBox;
    }


    static VBox DisplayClassrooms() throws SQLException {
        VBox vBox=new VBox();
        vBox.getStyleClass().add("ClassContainers");
        vBox.setPadding(new Insets(20));
        vBox.setAlignment(Pos.CENTER);
        Classroom[] classesArray = Classroom.classQuery();
        vBox.getChildren().clear();
        HBox ClassesRow = new HBox(10);
        ClassesRow.setSpacing(20);
        int i = 0;
        for (Classroom c : classesArray) {
            Button classBtn = Classroom.getClassButton(c);
            ClassesRow.getChildren().add(classBtn);
            i++;
            if (i % 10 == 0 || i == classesArray.length) {
                vBox.getChildren().add(ClassesRow);
                ClassesRow = new HBox(10);
            }
        }
        return vBox;
    }


//    private static Button getClassBtn(Classroom c) throws SQLException {
//        Button classBtn=Classroom.getClassButton(c);
//        classBtn.setOnAction(event -> seeClassDetails(event, c));
//        return classBtn;
//    }


}
