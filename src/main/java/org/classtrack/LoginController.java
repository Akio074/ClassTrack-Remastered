package org.classtrack;
//import static org.classtrack.PsqlConnection.conn;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;

import static org.classtrack.PsqlConnection.conn;

public class LoginController {

    @FXML
    private AnchorPane root;

    @FXML
    private TextField userid;

    @FXML
    private PasswordField passwd;

    @FXML
    private Button enter;

    @FXML
    private Button reset;

    @FXML
    private Label Message;

//login
    @FXML
    public void login(ActionEvent e) {
        String user_id=userid.getText();
        String password=passwd.getText();
        StaffMember staffMem;
        StaffLogin LoggedInUser;
        try {

            PreparedStatement auth = conn.prepareStatement("SELECT \"Password\" from \"Staff_Member\" WHERE \"Staff_id\"=?;");
            auth.setString(1,user_id);
            ResultSet SetPasswd=auth.executeQuery();
            SetPasswd.next();
            if (password.equals(SetPasswd.getString("Password"))) {
                PreparedStatement userInfo = conn.prepareStatement("SELECT * FROM \"Staff_Member\" WHERE \"Staff_id\"=?;");
                userInfo.setString(1,user_id);
                ResultSet user = userInfo.executeQuery();
                user.next();
                staffMem=StaffMember.staffInfo(user);
                StaffLogin.setStaff(staffMem);
                try{
                    Parent root= FXMLLoader.load(Objects.requireNonNull(App.class.getResource("Home.fxml")));
                    Stage stage=(Stage) ((Node)e.getSource()).getScene().getWindow();
                    Scene scene=new Scene(root);
                    stage.setScene(scene);
                    stage.show();
                }catch (IOException sceneException){
                    Message.setText("Home.fxml wasn't loaded!!");
                    sceneException.printStackTrace();
                }
            }
            else {
                reset(null);
                Message.setText("Incorrect Staff id or Password!!");
            }

        }catch (SQLException DataRetrival){
            //Set Error page.
            Message.setText("Data can't be retrieved!!");
            DataRetrival.printStackTrace();
        }
    }
//    Reset
    @FXML
    public void reset(ActionEvent e) {
        userid.setText("");
        passwd.setText("");
    }
// Staff count
    @FXML
    public static int staffCount() throws SQLException {
        PreparedStatement count= PsqlConnection.conn.prepareStatement("SELECT COUNT(\"Staff_id\") FROM \"Staff_Member\";");
        return Integer.parseInt(String.valueOf(count.executeQuery()));
    }
}
