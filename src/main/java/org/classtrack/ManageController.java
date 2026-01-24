package org.classtrack;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.ResourceBundle;

import static org.classtrack.Config.getLabel;


public class ManageController implements Initializable {
    StaffMember currentUser = StaffLogin.getStaff();

    @FXML
    private Circle ProfileLogo;

    @FXML
    private HBox NavigationBar;

    @FXML
    private VBox SubNaviBar;

    @FXML
    private VBox Content;

//    private Button Manage;

    @FXML
    private Button manageClassroomButton;

    @FXML
    private Button manageStaffButton;

    static boolean pageFlage=true;

    //    Navigation Bar Functions
    @FXML
    void homeButton(ActionEvent event) {
        NaviBar.home(event);
    }

    @FXML
    void classesButton(ActionEvent event) {
        NaviBar.classes(event);
    }

    @FXML
    void scheduleButton(ActionEvent event) { NaviBar.schedule(event); }

    @FXML
    void profileButton(ActionEvent event) {
        NaviBar.profile(event);
    }



    //Basic Functions

    static TextField getManageTextField(String promptTxt){
        TextField typeInput=new TextField();
        typeInput.setPromptText(promptTxt);
        return typeInput;
    }
    static Label getManageLabel(String labelMsg){
        Label type=new Label(labelMsg);
        type.setFont(Font.font(25));
        type.setTextFill(Color.WHITE);
        return type;
    }
    static HBox getManageHBox(ArrayList<Control> elements){
        HBox newBox=new HBox();
        newBox.setSpacing(30);
        newBox.setPadding(new Insets(30));
        newBox.setAlignment(Pos.CENTER);
        for(Control e:elements){
            newBox.getChildren().add(e);
        }
        return newBox;
    }


    static Button getManageButtons(String s,String type){
        Button b=new Button(s);
        switch (type) {
            case "g":
                b.getStyleClass().add("GreenButtons");
                break;
            case "r":
                b.getStyleClass().add("RedButtons");
        }
        b.setFont(Font.font(25));
        return b;
    }

    //SubNaviBar Buttons
    Button getSubNaviButton(String Btitle) {
        Button b = new Button(Btitle);
        b.setPrefWidth(326);
        b.setPrefHeight(100);
        b.setTextFill(Color.rgb(190, 190, 190, 0.911));
        b.setFont(new Font(25));
        b.setAlignment(Pos.CENTER);
        b.getStyleClass().add("NavigationButton");
        return b;
    }

    //Separator
    Separator getSeparator() {
        Separator s = new Separator();
        s.setPadding(new Insets(5, 0, 5, 0));
        return s;
    }

    //ArrayList
    ArrayList<Control> getArrayList(Control... controls){
        return new ArrayList<>(Arrays.asList(controls));
    }

    //Managing CSS of Side NaviBar
    static void setCSSNaviBars(Control c,Control... elements){
        for(Control e:elements){
            e.getStyleClass().remove("CurrentPage");
        }
        c.getStyleClass().add("CurrentPage");
    }
    //Managing CSS of SubNaviBar
    void setCSSSubNaviBars(ArrayList<Control> elements, Control c){
        for(Control e:elements){
            if(e.equals(c)){
                e.getStyleClass().add("CurrentPage");
            }
            else {
                e.getStyleClass().remove("CurrentPage");
            }
        }
    }

    //Setting RStatus
    static void settingRstatus(Label RStatus,String s, int i) {
        if (i == 1) {
            RStatus.setTextFill(Color.LIME);
        }else {
            RStatus.setTextFill(Color.RED);
        }
        RStatus.setText(s);
        PauseTransition showmsg = new PauseTransition(Duration.seconds(5));
        showmsg.setOnFinished(event -> RStatus.setText(null));
        showmsg.play();
    }

    //    Initialize Function
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        Config.setPage("Manage");
        ProfileLogo.setFill(new ImagePattern(NaviBar.NavibarInitialize(currentUser, NavigationBar)));
        Button manage=(Button)NavigationBar.getChildren().get(NavigationBar.getChildren().size()-3);
        if(pageFlage){
            manageClassroomButton.fire();
        }else {
            manageStaffButton.fire();
        }
        manage.getStyleClass().add("CurrentPage");
    }


//=============================================================================================================================================

    //Side NaviBar Management Buttons

    //    Manage Establishments


    @FXML
    void manageClassroom(ActionEvent event) {
        SubNaviBar.getChildren().clear();
        pageFlage=true;

        //Create Establishment management Buttons and Their ArrayList
        Button createClassroom = getSubNaviButton("Create");
        Button updateClassroom = getSubNaviButton("Update");
        Button deleteClassroom = getSubNaviButton("Delete");
        Button manageEstablishmentType=getSubNaviButton("New Type");
        ArrayList<Control> SubNaviElements=getArrayList(createClassroom,getSeparator(),updateClassroom,getSeparator(),deleteClassroom,getSeparator(),manageEstablishmentType,getSeparator());

        //Adding Buttons to SubNaviBar
        SubNaviBar.getChildren().addAll(SubNaviElements);

        //Assigning Functions to Each Button in SubNaviBar
        createClassroom.setOnAction(event1 -> createClassroom(event,SubNaviElements,createClassroom));
        updateClassroom.setOnAction(event1 -> updateClassroom(SubNaviElements,updateClassroom));
        deleteClassroom.setOnAction(event1 -> deleteClassroom(SubNaviElements,deleteClassroom));
        manageEstablishmentType.setOnAction(event1 -> {
            try {
                manageEstablishmentType(Content,SubNaviElements,manageEstablishmentType);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });

        //Managing CSS of NaviBar Buttons
        setCSSNaviBars(manageClassroomButton,manageStaffButton);


        //Firing Default Button
        updateClassroom.fire();
    }



    //Manage Staff


    @FXML
    void manageStaff(ActionEvent event) {
        SubNaviBar.getChildren().clear();
        pageFlage=false;

        //Creating Staff Management Buttons and Their ArrayList
        Button createStaffMember = getSubNaviButton("Create");
        Button updateStaffMember = getSubNaviButton("Update");
        Button deleteStaffMember = getSubNaviButton("Delete");
        Button manageStaffMemberRole =getSubNaviButton("New Role");
        ArrayList<Control> SubNaviElements=getArrayList(createStaffMember,getSeparator(),updateStaffMember,getSeparator(),deleteStaffMember,getSeparator(),manageStaffMemberRole,getSeparator());

        //Assigning Functions to SubNaviBar Buttons
        createStaffMember.setOnAction(event1 -> createStaffMember(event,SubNaviElements,createStaffMember));
        updateStaffMember.setOnAction(event1 -> updateStaffMember(SubNaviElements,updateStaffMember));
        deleteStaffMember.setOnAction(event1 -> deleteStaffMember(SubNaviElements,deleteStaffMember));
        manageStaffMemberRole.setOnAction(event1 -> {
            try {
                manageStaffMemberRole(Content,SubNaviElements,manageStaffMemberRole);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });
        SubNaviBar.getChildren().addAll(SubNaviElements);

        //Managing Side NaviBar CSS
        setCSSNaviBars(manageStaffButton,manageClassroomButton);

        //Firing Staff Management Default Button
        updateStaffMember.fire();
    }





//=============================================================================================================================================



    //    Classroom Update Functions



//    Creation function is in Redirection Functions for Classroom

    //Update Establishment Information
    void updateClassroom(ArrayList<Control> SubNaviButtons,Button currentButton) {
        Content.getChildren().clear();
        Content.getChildren().add(getLabel("Update Establishments"));
        setCSSSubNaviBars(SubNaviButtons,currentButton);
        try {
            Content.getChildren().add(DisplayClassrooms(true));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    //Delete an Establishment
    void deleteClassroom(ArrayList<Control> SubNaviButtons,Button currentButton) {
        Content.getChildren().clear();
        setCSSSubNaviBars(SubNaviButtons,currentButton);
        Content.getChildren().add(getLabel("Delete Establishments"));
        try {
            Content.getChildren().add(DisplayClassrooms(false));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    //Manage Allowed Establishment Types
    static void manageEstablishmentType(VBox Content,ArrayList<Control> SubNaviButtons,Button currentButton) throws SQLException {
        Content.getChildren().clear();
        for(Control b: SubNaviButtons) {
            if (b instanceof Button) {
                b.getStyleClass().remove("CurrentPage");
            }
        }
        currentButton.getStyleClass().add("CurrentPage");
        Content.getChildren().add(getLabel("Manage Establishments Types"));
        Content.setAlignment(Pos.TOP_CENTER);
        Content.setPadding(new Insets(30));

        Label RStatus=new Label();
        RStatus.setFont(Font.font(20));

        ArrayList<Control> elements=new ArrayList<Control>();

        TextField createType=getManageTextField("New Type");
        ChoiceBox<String> deleteType=new ChoiceBox<String >();
        deleteType.getItems().addAll(Establishments.getType());
        deleteType.setValue(Establishments.getType().get(0));
        deleteType.setPrefHeight(52);
        Button create=getManageButtons("Create","g");
        create.setOnAction(event -> {
            if(createType.getText().isEmpty()){
                settingRstatus(RStatus,"New Type Can't be Empty!!",0);
                return;
            }
            try {
                if(Establishments.createType(createType.getText())){
                    settingRstatus(RStatus,"New Type Created Successfully",1);
                }
                else {
                    settingRstatus(RStatus,"New Type Creation Failed",0);
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });
        Button delete=getManageButtons("Delete","r");
        delete.setOnAction(event -> {
            try {
                if(Establishments.deleteType(deleteType.getValue())){
                    settingRstatus(RStatus,"Establishment Type Deleted Successfully",1);
                }
                else {
                    settingRstatus(RStatus,"Establishment Type Deletion Failed",0);
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });
        elements.add(RStatus);
        Content.getChildren().add(getManageHBox(elements));
        elements.clear();
        elements.add(getManageLabel("Create New Type :"));
        elements.add(createType);
        elements.add(create);
        Content.getChildren().add(getManageHBox(elements));
        elements.clear();
        elements.add(getManageLabel("Delete Establishment Type:"));
        elements.add(deleteType);
        elements.add(delete);
        Content.getChildren().add(getManageHBox(elements));
    }





    //    Getting Classroom Buttons
    static VBox DisplayClassrooms(boolean f) throws SQLException {
        VBox vBox = new VBox();
        vBox.getStyleClass().add("ClassContainers");
        vBox.setPadding(new Insets(20));
        vBox.setAlignment(Pos.CENTER);
        Classroom[] classesArray = Classroom.classQuery();
//        vBox.getChildren().clear();
        HBox ClassesRow = new HBox();
        ClassesRow.setSpacing(20);
        int i = 0;
        for (Classroom c : classesArray) {
            Button classBtn = getClassBtn(c, f);
            ClassesRow.getChildren().add(classBtn);
            i++;
            if (i % 10 == 0 || i == classesArray.length) {
                vBox.getChildren().add(ClassesRow);
                ClassesRow = new HBox(20);
            }
        }
        return vBox;
    }

    private static Button getClassBtn(Classroom c, boolean f) throws SQLException {
        Button classBtn =Classroom.getClassButton(c);
        if (f) {
            classBtn.setOnAction(event -> updateClassDetails(event, c));
        } else {
            classBtn.setOnAction(event -> deleteClassDetails(event, c));
        }
        return classBtn;
    }

    //    Redirection Functions for Classroom
    void createClassroom(ActionEvent event,ArrayList<Control> SubNaviButtons,Button currentButton) {
        try {
            ClassInfo.setClassroom(null);
            Parent root = FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("UpdateClassroom.fxml")));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException sceneException) {
            for(Control b: SubNaviButtons) {
                if (b instanceof Button) {
                    b.getStyleClass().remove("CurrentPage");
                }
            }
            currentButton.getStyleClass().add("CurrentPage");
            throw new RuntimeException(sceneException);
        }
    }

    static void updateClassDetails(ActionEvent event, Classroom c) {
        ClassInfo.setClassroom(c);
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("UpdateClassroom.fxml")));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException sceneException) {
            throw new RuntimeException(sceneException);
        }
    }

    static void deleteClassDetails(ActionEvent event, Classroom c) {
        ClassInfo.setClassroom(c);
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("DeleteClassroom.fxml")));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException sceneException) {
            throw new RuntimeException(sceneException);
        }
    }



//=============================================================================================================================================



    //    StaffMember Update Function
    void updateStaffMember(ArrayList<Control> SubNaviButtons,Button currentButton) {
        Content.getChildren().clear();
        setCSSSubNaviBars(SubNaviButtons,currentButton);
        Content.getChildren().add(getLabel("Update StaffMembers"));
        try {
            Content.getChildren().add(DisplayStaffMembers(true));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    void deleteStaffMember(ArrayList<Control> SubNaviButtons,Button currentButton) {
        Content.getChildren().clear();
        setCSSSubNaviBars(SubNaviButtons,currentButton);
        Content.getChildren().add(getLabel("Delete StaffMembers"));
        try {
            Content.getChildren().add(DisplayStaffMembers(false));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    //    Getting StaffMember Buttons
    static VBox DisplayStaffMembers(boolean f) throws SQLException {
        VBox vBox = new VBox();
        vBox.getStyleClass().add("ClassContainers");
        vBox.setPadding(new Insets(20));
        vBox.setAlignment(Pos.CENTER);
        StaffMember[] StaffArray = StaffMember.staffQuery();
        vBox.getChildren().clear();
        HBox staffMembersRow = new HBox(10);
        staffMembersRow.setSpacing(20);
        int i = 0;
        for (StaffMember s : StaffArray) {
            Button staffBtn = getStaffBtn(s, f);
            staffMembersRow.getChildren().add(staffBtn);
            i++;
            if (i % 10 == 0 || i == StaffArray.length) {
                vBox.getChildren().add(staffMembersRow);
                staffMembersRow = new HBox(10);
            }
        }
        return vBox;
    }

    public static Button getStaffBtn(StaffMember s, boolean f) throws SQLException {
        Button staffBtn = new Button(s.staff_id);
        staffBtn.setPrefWidth(128.8);
        staffBtn.setPrefHeight(52);
        staffBtn.setFont(Font.font(20));
        staffBtn.setTextFill(Color.WHITE);
        if (StaffMember.staffStatus(s.staff_id, LocalDate.now(), LocalTime.now())) {
            staffBtn.getStyleClass().add("GreenButtons");
        } else {
            staffBtn.getStyleClass().add("RedButtons");
        }
        if (f) {
            staffBtn.setOnAction(event -> {
                updateStaffDetails(event, s);
            });
        } else {
            staffBtn.setOnAction(event -> {
                deleteStaffDetails(event, s);
            });
        }
        return staffBtn;
    }

    //    Redirection Functions for StaffMember
    void createStaffMember(ActionEvent event,ArrayList<Control> SubNaviButtons,Button currentButton) {
        StaffInfo.setStaff(null);
        try {
            StaffInfo.setStaff(null);
            Parent root = FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("UpdateStaffMember.fxml")));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException sceneException) {
            Content.getChildren().clear();
            for(Control b: SubNaviButtons) {
                if (b instanceof Button) {
                    b.getStyleClass().remove("CurrentPage");
                }
            }
            currentButton.getStyleClass().add("CurrentPage");
            throw new RuntimeException(sceneException);
        }
    }

    static void updateStaffDetails(ActionEvent event, StaffMember s) {
        StaffInfo.setStaff(s);
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("UpdateStaffMember.fxml")));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException sceneException) {
            throw new RuntimeException(sceneException);
        }
    }

    static void deleteStaffDetails(ActionEvent event, StaffMember s) {
        StaffInfo.setStaff(s);
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("DeleteStaffMember.fxml")));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException sceneException) {
            throw new RuntimeException(sceneException);
        }
    }

    static void manageStaffMemberRole(VBox Content,ArrayList<Control> SubNaviButtons,Button currentButton) throws SQLException {
        Content.getChildren().clear();
        Content.getChildren().add(getLabel("Manage StaffMember Roles"));
        Content.setAlignment(Pos.TOP_CENTER);
        Content.setPadding(new Insets(30));
        for(Control b: SubNaviButtons) {
            if (b instanceof Button) {
                b.getStyleClass().remove("CurrentPage");
            }
        }
        currentButton.getStyleClass().add("CurrentPage");
        Label RStatus=new Label();
        RStatus.setFont(Font.font(20));
        ArrayList<Control> elements=new ArrayList<Control>();
        TextField createRole =getManageTextField("New Role");
        ChoiceBox<String> deleteRole =new ChoiceBox<String >();
        deleteRole.getItems().addAll(Roles.getRole());
        deleteRole.setValue(Roles.getRole().get(0));
        deleteRole.setPrefHeight(52);
        Button create=getManageButtons("Create","g");
        create.setOnAction(event -> {
            if(createRole.getText().isEmpty()){
                settingRstatus(RStatus,"New Role Can't be Empty!!",0);
                return;
            }
            try {
                if(Roles.createRole(createRole.getText())){
                    settingRstatus(RStatus,"New Role Created Successfully",1);
                }
                else {
                    settingRstatus(RStatus,"New Role Creation Failed",0);
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });
        Button delete=getManageButtons("Delete","r");
        delete.setOnAction(event -> {
            try {
                if(Roles.deleteRole(deleteRole.getValue())){
                    settingRstatus(RStatus,"Staff Member Role Deleted Successfully",1);
                }
                else {
                    settingRstatus(RStatus,"Staff Member Role Deletion Failed",0);
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });
        elements.add(RStatus);
        Content.getChildren().add(getManageHBox(elements));
        elements.clear();
        elements.add(getManageLabel("Create New Role :"));
        elements.add(createRole);
        elements.add(create);
        Content.getChildren().add(getManageHBox(elements));
        elements.clear();
        elements.add(getManageLabel("Delete Staff Member Role:"));
        elements.add(deleteRole);
        elements.add(delete);
        Content.getChildren().add(getManageHBox(elements));
    }



}

