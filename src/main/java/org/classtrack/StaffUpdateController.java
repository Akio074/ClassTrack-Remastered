package org.classtrack;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Objects;
import java.util.ResourceBundle;
import java.util.regex.Pattern;

public class StaffUpdateController implements Initializable {

    //User Login
    StaffMember currentUser = StaffLogin.getStaff();

    //StaffMember
    StaffMember s = StaffInfo.getStaff();

    //ClassTrack Logo
    @FXML
    private ImageView ClassTrackLogo;

    @FXML
    private Circle ProfileLogo;

    //Navigation Bar
    @FXML
    private HBox NavigationBar;

    @FXML
    private Button BackButton;

    @FXML
    private Button Classes;

    @FXML
    private AnchorPane Content;

    @FXML
    private Button Update;

    @FXML
    private RadioButton Female;

    @FXML
    private Button Home;

    @FXML
    private Label IDShape;

    @FXML
    private RadioButton Male;

    private String gender;

    @FXML
    private RadioButton Others;

    @FXML
    private Button Profile;

    @FXML
    private Label RStatus;

    @FXML
    private Button Schedule;

    @FXML
    private DatePicker UDoB;

    @FXML
    private DatePicker UDoJ;

    @FXML
    private TextField UStaffAddress;

    @FXML
    private TextField UStaffEdu;

    @FXML
    private PasswordField UStaffpasswd;

    @FXML
    private PasswordField UStaffpasswdconfirm;

    @FXML
    private TextField UStaffcontactno;

    @FXML
    private TextField UStaffid;

    @FXML
    private TextField UStaffmailadd;

    @FXML
    private TextField UStaffname;

    @FXML
    private ChoiceBox<String > UStaffrole;

    @FXML
    private TextField UStaffsal;

    @FXML
    private Label WindowTitle;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ProfileLogo.setFill(new ImagePattern(NaviBar.NavibarInitialize(currentUser, NavigationBar)));
        UStaffrole.getItems().clear();
        if (s == null) {
            WindowTitle.setText("Create New Staff Member");
            Update.setText("Create");
            try {
                UStaffrole.getItems().addAll(Roles.getRole());
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            try {
                UStaffrole.setValue(Roles.getRole().get(0));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            Timeline EstTyperefresh = new Timeline(new KeyFrame(Duration.seconds(1), event -> IDShape.setText(UStaffrole.getValue())));
            EstTyperefresh.setCycleCount(Timeline.INDEFINITE);
            EstTyperefresh.play();

            Update.setOnAction(event ->
            {
                try {
                    createClassroom();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            });
        } else {
            WindowTitle.setText("Update  Staff Member  Information");
            UStaffid.setText(s.staff_id);
            UStaffname.setText(s.name);
            if(!(s.staff_id.equals(currentUser.staff_id))){
                UStaffpasswd.setDisable(true);
                UStaffpasswdconfirm.setDisable(true);
            }
            switch (s.gender){
                case "m": Male.setSelected(true);
                break;
                case "f": Female.setSelected(true);
                break;
                case "o": Others.setSelected(true);
            }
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
            Update.setText("Update");
            Update.setOnAction(event1 -> {
                try {
                    updateStaffMember();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            });
            if(!(currentUser.role.equals("Admin"))){
                UStaffid.setDisable(true);
                Male.setDisable(true);
                Female.setDisable(true);
                Others.setDisable(true);
                UStaffrole.setDisable(true);
                UDoB.setDisable(true);
                UDoJ.setDisable(true);
                UStaffEdu.setDisable(true);
                UStaffsal.setDisable(true);
                BackButton.setOnAction(event -> Profile.fire());
            }
        }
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

    boolean CheckInput() {
        UStaffid.getStyleClass().remove("RedField");
        UStaffname.getStyleClass().remove("RedField");
        Male.getStyleClass().remove("RedField");
        Female.getStyleClass().remove("RedField");
        Others.getStyleClass().remove("RedField");
        UStaffpasswd.getStyleClass().remove("RedField");
        UStaffpasswdconfirm.getStyleClass().remove("RedField");
        UDoB.getStyleClass().remove("RedField");
        UDoJ.getStyleClass().remove("RedField");
        UStaffAddress.getStyleClass().remove("RedField");
        UStaffEdu.getStyleClass().remove("RedField");
        UStaffsal.getStyleClass().remove("RedField");
        UStaffsal.getStyleClass().remove("RedField");
        UStaffmailadd.getStyleClass().remove("RedField");
        UStaffcontactno.getStyleClass().remove("RedField");
        if (UStaffid.getText().isEmpty()) {
            settingRstatus("Staff Member ID is Empty!!", 0);
            UStaffid.getStyleClass().add("RedField");
            return true;
        }
        if (UStaffname.getText().isEmpty()) {
            settingRstatus("Staff Member Name is Empty!!", 0);
            UStaffname.getStyleClass().add("RedField");
            return true;
        }
        if(!Male.isSelected() && !Female.isSelected() && !Others.isSelected()){
            settingRstatus("Staff Member Gender isn't selected!!",0);
            Male.getStyleClass().add("RedField");
            Female.getStyleClass().add("RedField");
            Others.getStyleClass().add("RedField");
            return true;
        }
        if(Male.isSelected()){
            gender="m";
        }else if(Female.isSelected()){
            gender="f";
        }else if(Others.isSelected()){
            gender="o";
        }
        if(!UStaffpasswd.isDisabled()) {
            if (UStaffpasswd.getText().isEmpty()) {
                settingRstatus("Staff Member Password Empty", 0);
                UStaffpasswd.getStyleClass().add("RedField");
                return true;
            }
            if (UStaffpasswd.getText().length() < 6 || !UStaffpasswd.getText().matches(".*[^a-zA-Z0-9]*.") || !Pattern.compile("[0-9]").matcher(UStaffpasswd.getText()).find()) {
                settingRstatus("Password must at least 6 Characters long including a Special Character and a Number", 0);
                UStaffpasswd.getStyleClass().add("RedField");
                return true;
            }
            if (UStaffpasswdconfirm.getText().isEmpty()) {
                settingRstatus("Password must include a Special Character and a Number", 0);
                UStaffpasswdconfirm.getStyleClass().add("RedField");
                return true;
            }
            if (!UStaffpasswd.getText().equals(UStaffpasswdconfirm.getText())) {
                settingRstatus("Password Field Doesn't match Confirm Password Field", 0);
                UStaffpasswd.getStyleClass().add("RedField");
                UStaffpasswdconfirm.getStyleClass().add("RedField");
                return true;
            }
        }
        if (UDoB.getValue()==null) {
            settingRstatus("Staff Member Date of Birth is Empty!!", 0);
            UDoB.getStyleClass().add("RedField");
            return true;
        }
        if (UDoJ.getValue()==null) {
            settingRstatus("Staff Member Date of Joining is Empty!!", 0);
            UDoJ.getStyleClass().add("RedField");
            return true;
        }
        if (UDoB.getValue().isAfter(LocalDate.now().minusYears(18)) || UDoJ.getValue().isBefore(UDoB.getValue().plusYears(18))){
            settingRstatus("Staff Member Must be at least 18 years old!!",0);
            UDoJ.getStyleClass().add("RedField");
            return true;
        }
        if(UDoB.getValue().isBefore(UDoB.getValue())){
            settingRstatus("Joining Date Can't be Before Birth Date!!",0);
            UDoB.getStyleClass().add("RedField");
            return true;
        }
        if (UStaffAddress.getText().isEmpty()) {
            settingRstatus("Staff Member Address is Empty!!", 0);
            UStaffAddress.getStyleClass().add("RedField");
            return true;
        }
        if (UStaffEdu.getText().isEmpty()) {
            settingRstatus("Staff Member Education is Empty!!", 0);
            UStaffEdu.getStyleClass().add("RedField");
            return true;
        }
        if (UStaffsal.getText().isEmpty()) {
            settingRstatus("Staff Member Salary is Empty!!", 0);
            UStaffsal.getStyleClass().add("RedField");
            return true;
        }
        if (UStaffmailadd.getText().isEmpty()) {
            settingRstatus("Staff Member Mail Address is Empty!!", 0);
            UStaffmailadd.getStyleClass().add("RedField");
            return true;
        }
        if(!UStaffmailadd.getText().contains("@") && !UStaffmailadd.getText().contains(".com")){
            settingRstatus("Invalid Mail Address (Must Contain '@' and '.com')!!", 0);
            UStaffmailadd.getStyleClass().add("RedField");
            return true;
        }
        if (UStaffcontactno.getText().isEmpty()) {
            settingRstatus("Staff Member Contact Number is Empty!!", 0);
            UStaffcontactno.getStyleClass().add("RedField");
            return true;
        }
        if(UStaffcontactno.getText().length()!=10){
            settingRstatus("Contact Number must be 10 Digit Long!!", 0);
            UStaffcontactno.getStyleClass().add("RedField");
            return true;
        }
        return false;
    }

    void updateStaffMember() throws SQLException {
        if(CheckInput()){
            return;
        }
        boolean status=false;
        try{
            status=StaffMember.updateStaffMember(s.staff_id, UStaffid.getText(),UStaffname.getText(),s.passwd,UStaffrole.getValue(), UDoB.getValue(),UStaffAddress.getText(),UStaffsal.getText(),UDoJ.getValue(),UStaffEdu.getText(),gender,UStaffmailadd.getText(),UStaffcontactno.getText());
        } catch (SQLException e) {
            settingRstatus("SomeThing went Wrong!!",0);
        }
        if (status) {
            RStatus.setTextFill(Color.LIME);
            settingRstatus("Staff Member Information Updated Successful!!", 1);
        } else {
            settingRstatus("Staff Member Information Not Updated!!", 0);
        }
    }

    void createClassroom() throws SQLException {
        if(CheckInput()){
            return;
        }
        boolean status=false;
        try{
            status=StaffMember.createStaffMember(UStaffid.getText(),UStaffname.getText(),UStaffpasswd.getText(),UStaffrole.getValue(), UDoB.getValue(),UStaffAddress.getText(),UStaffsal.getText(),UDoJ.getValue(),UStaffEdu.getText(),gender,UStaffmailadd.getText(),UStaffcontactno.getText());
        } catch (SQLException e) {
            settingRstatus("SomeThing went Wrong!!",0);
        }
        if (status) {
            RStatus.setTextFill(Color.LIME);
            settingRstatus("Staff Member Created Successful!!", 1);
        } else {
            settingRstatus("Staff Member Not Created!!", 0);
        }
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
}
