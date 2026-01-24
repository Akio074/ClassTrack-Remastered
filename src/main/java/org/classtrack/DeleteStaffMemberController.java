package org.classtrack;

import javafx.animation.PauseTransition;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.Objects;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class DeleteStaffMemberController implements Initializable {
    //User Login
    StaffMember currentUser = StaffLogin.getStaff();

    //StaffMember
    StaffMember s = StaffInfo.getStaff();

    @FXML
    private Label IDShape;

    @FXML
    private HBox NavigationBar;

    @FXML
    private Circle ProfileLogo;

    @FXML
    private Label RStatus;

    @FXML
    private DatePicker UDoB;

    @FXML
    private DatePicker UDoJ;

    @FXML
    private TextField UStaffAddress;

    @FXML
    private TextField UStaffEdu;

    @FXML
    private TextField UStaffcontactno;

    @FXML
    private RadioButton Male;

    @FXML
    private RadioButton Female;

    @FXML
    private RadioButton Others;

    private String gender;

    @FXML
    private TextField UStaffid;

    @FXML
    private TextField UStaffmailadd;

    @FXML
    private TextField UStaffname;

    @FXML
    private ChoiceBox<String> UStaffrole;

    @FXML
    private TextField UStaffsal;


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
    void scheduleButton(ActionEvent event) {
        NaviBar.schedule(event);
    }

    @FXML
    void profileButton(ActionEvent event) {
        NaviBar.profile(event);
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

    void settingRstatus(String s, int i) {
        if (i == 1) {
            RStatus.setTextFill(Color.LIME);
        }
        RStatus.setText(s);
        PauseTransition showmsg = new PauseTransition(Duration.seconds(5));
        showmsg.setOnFinished(event -> RStatus.setText(null));
        showmsg.play();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ProfileLogo.setFill(new ImagePattern(NaviBar.NavibarInitialize(currentUser, NavigationBar)));
        UStaffid.setText(s.staff_id);
        UStaffname.setText(s.name);
        UStaffrole.getItems().clear();
        Male.setOnAction(event -> {
            if (Male.isSelected()) {
                gender = "m";
            }
        });
        Female.setOnAction(event -> {
            if (Female.isSelected()) {
                gender = "f";
            }
        });
        Others.setOnAction(event -> {
            if (Others.isSelected()) {
                gender = "o";
            }
        });
        try {
            UStaffrole.getItems().addAll(Roles.getRole());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        UStaffrole.setValue(s.role);
        IDShape.setText(UStaffname.getText() + "\n" + UStaffrole.getValue());
        UDoB.setValue(s.date_of_birth.toLocalDate());
        UDoJ.setValue(s.date_joined.toLocalDate());
        UStaffAddress.setText(s.address);
        UStaffEdu.setText(s.education);
        UStaffsal.setText(String.valueOf(s.salary));
        UStaffmailadd.setText(s.mail);
        UStaffcontactno.setText(s.contact);
    }

    @FXML
    void deleteStaffMember(ActionEvent event) throws SQLException {
        if (UStaffid.getText().isEmpty()) {
            settingRstatus("Staff Member Id can't be Empty!!", 0);
            return;
        }
        if (StaffMember.deleteStaffMember(s.staff_id)) {
            settingRstatus("Staff Member Deletion Successful", 1);
        } else {
            settingRstatus("Staff Member Deletion Failed", 0);
        }
    }
}
