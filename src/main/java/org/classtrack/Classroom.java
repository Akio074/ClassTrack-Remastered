package org.classtrack;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

import static org.classtrack.PsqlConnection.conn;

/*
    variables:-
    cid
    type
    status
    fac
    loc
    des

    functions:-
    classInfo()
    classCount()
    createClassroom()
    updateClassroom()
    deleteClassroom()
    classQuery()
    classReserve()

 */

public class Classroom {
    protected String cid,type,fac,loc,des;
    protected long capacity;

    public static Classroom classInfo(ResultSet r) throws SQLException {
        Classroom c=new Classroom();
        c.cid=r.getString("Classroom_id");
        c.type=r.getString("Type");
        c.fac=r.getString("Facilities");
        c.loc=r.getString("Location");
        c.des=r.getString("Description");
        c.capacity=r.getInt("Capacity");
        return c;
    }
    public static int classCount() throws SQLException {
        PreparedStatement count= PsqlConnection.conn.prepareStatement("SELECT COUNT(\"Classroom_id\") FROM \"Classroom\";");
        ResultSet Rcount= count.executeQuery();
        Rcount.next();
        int c=Integer.parseInt(Rcount.getString("count"));
        count.close();
        return c;
    }
    public static boolean createClassroom(String cid,String type, String fac,String loc, String des,long capacity) throws SQLException {
        PreparedStatement createClass=conn.prepareStatement("INSERT INTO \"Classroom\" VALUES(?,?,?,?,?,?);");
        createClass.setString(1,cid);
        createClass.setString(2,fac);
        createClass.setString(3,loc);
        createClass.setString(4,des);
        createClass.setString(5,type);
        createClass.setLong(6,capacity);
        boolean f= createClass.executeUpdate()==1;
        createClass.close();
        return f;
    }
    public static boolean updateClassroom(String oldcid,String cid,String type, String fac,String loc, String des,long capacity) throws SQLException {
        PreparedStatement updateClass=conn.prepareStatement("UPDATE \"Classroom\" SET \"Classroom_id\"=?,\"Type\"=?, \"Facilities\"=?, \"Location\"=?, \"Description\"=?,\"Capacity\"=? WHERE \"Classroom_id\"=?;");
        updateClass.setString(1,cid);
        updateClass.setString(2,type);
        updateClass.setString(3,fac);
        updateClass.setString(4,loc);
        updateClass.setString(5,des);
        updateClass.setLong(6,capacity);
        updateClass.setString(7,oldcid);
        boolean f= updateClass.executeUpdate()==1;
        updateClass.close();
        return f;
    }
    public static boolean deleteClassroom(String cid) throws SQLException {
        PreparedStatement deleteClass =conn.prepareStatement("DELETE FROM \"Classroom\" WHERE \"Classroom_id\"=?;");
        deleteClass.setString(1,cid);
        boolean f=deleteClass.executeUpdate()==1;
        deleteClass.close();
        return f;
    }

    public static boolean classStatus(String cid,LocalDate date,LocalTime StartT) throws SQLException {
        PreparedStatement StatusQuery=conn.prepareStatement("SELECT \"End_Time\" FROM \"Schedule\" WHERE \"Classroom_id\" = ? and \"Date\"=? and \"Start_Time\"<=? ORDER BY \"End_Time\" desc;");
        StatusQuery.setString(1,cid);
        StatusQuery.setDate(2,Date.valueOf(date));
        StatusQuery.setTime(3,Time.valueOf(StartT));
        ResultSet times=StatusQuery.executeQuery();
        if(times.next()) {
            LocalTime end = LocalTime.parse(times.getString("End_Time"));
            return end.isBefore(StartT);
        }else {
            return true;
        }
    }

    public static Classroom[] classQuery() throws SQLException {
        int count=classCount();
        Classroom[] classes = new Classroom[count];
        PreparedStatement classInfo=conn.prepareStatement("SELECT * FROM \"Classroom\" ORDER BY \"Classroom_id\";");
        ResultSet classesData=classInfo.executeQuery();
        int i=0;
        while (classesData.next()){
            classes[i]=Classroom.classInfo(classesData);
            i++;
        }
        classInfo.close();
        return classes;
    }

    public static boolean classReserve(String cid, String staff_id, LocalDate date, String start, String end, String subject, String des,String div,String Class) throws SQLException {
        PreparedStatement classReserve=conn.prepareStatement("INSERT INTO \"Schedule\" VALUES(?,?,?,?,?,?,?,?,?);");
        classReserve.setString(1,staff_id);
        classReserve.setDate(2, Date.valueOf(date));
        classReserve.setTime(3,Time.valueOf(start));
        classReserve.setTime(4,Time.valueOf(end));
        classReserve.setString(5,subject);
        classReserve.setString(6,des);
        classReserve.setString(7,cid);
        classReserve.setString(8,div);
        classReserve.setString(9,Class);
        return classReserve.executeUpdate() == 1;
    }

    public static Button getClassButton(Classroom c) throws SQLException {
        Button classBtn = new Button(c.cid);
        classBtn.setPrefWidth(128.8);
        classBtn.setPrefHeight(52);
        classBtn.setFont(Font.font(20));
        classBtn.setTextFill(Color.WHITE);
        classBtn.setOnAction(event -> seeClassDetails(event, c));
        if (Classroom.classStatus(c.cid, LocalDate.now(), LocalTime.now())) {
            classBtn.getStyleClass().add("GreenButtons");
        } else {
            classBtn.getStyleClass().add("RedButtons");
        }
        return classBtn;
    }

    static void seeClassDetails(ActionEvent event, Classroom c){
        ClassInfo.setClassroom(c);
        try{
            Parent root= FXMLLoader.load(Objects.requireNonNull(NaviBar.class.getResource("ClassroomInformation.fxml")));
            Stage stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
            Scene scene=new Scene(root);
            stage.setScene(scene);
            stage.show();
        }catch (IOException sceneException) {
            throw new RuntimeException(sceneException);
        }
    }
}
