package org.classtrack;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import static org.classtrack.PsqlConnection.conn;

public class Schedule {
    protected String Staff_id,Subject,Des,Classroom_id,Class,Division,Status;
    protected Date date;
    protected Time Start_Time,End_Time;
    public static Schedule schInfo(ResultSet r) throws SQLException {
        Schedule classSch=new Schedule();
        classSch.Staff_id=r.getString("Staff_id");
        classSch.Subject=r.getString("Subject");
        classSch.date=r.getDate("Date");
        classSch.Start_Time=r.getTime("Start_time");
        classSch.End_Time=r.getTime("End_time");
        classSch.Subject=r.getString("Subject");
        classSch.Des=r.getString("Description");
        classSch.Classroom_id=r.getString("Classroom_id");
        classSch.Class=r.getString("Class");
        classSch.Division=r.getString("Division");
        return classSch;
    }

    public static TableView<Schedule> getSchTable(String sid,LocalDate date) throws SQLException {
        TableView<Schedule> ScheduleTable =new TableView<>();
        TableColumn<Schedule,String> sTime=new TableColumn<>("Time");
        TableColumn<Schedule,String> Start_Time=new TableColumn<>("Start Time");
        Start_Time.setPrefWidth(173);
        TableColumn<Schedule,String> End_Time=new TableColumn<>("End Time");
        End_Time.setPrefWidth(173);
        sTime.getColumns().addAll(Start_Time,End_Time);
        TableColumn<Schedule,String> Subject=new TableColumn<>("Subject");
        Subject.setPrefWidth(173);
        TableColumn<Schedule,String> Class=new TableColumn<>("Class");
        Class.setPrefWidth(173);
        TableColumn<Schedule,String> Div=new TableColumn<>("Division");
        Div.setPrefWidth(173);
        TableColumn<Schedule,String> Classroom_id=new TableColumn<>("Classroom");
        Classroom_id.setPrefWidth(173);
        TableColumn<Schedule,String> Status=new TableColumn<>("Status");
        Status.setPrefWidth(173);
        TableColumn<Schedule,String> Description=new TableColumn<>("Description");
        Description.setPrefWidth(174);
        ScheduleTable.getColumns().addAll(sTime,Subject,Class,Div,Classroom_id,Status,Description);
        Start_Time.setCellValueFactory(cellData -> {
            String time = cellData.getValue().Start_Time.toLocalTime().format(DateTimeFormatter.ofPattern("hh:mm a"));
            return new SimpleStringProperty(time);});
        End_Time.setCellValueFactory(cellData -> {
            String time = cellData.getValue().End_Time.toLocalTime().format(DateTimeFormatter.ofPattern("hh:mm a"));
            return new SimpleStringProperty(time);});
        Subject.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().Subject));
        Class.setCellValueFactory(cellData ->new SimpleStringProperty(cellData.getValue().Class));
        Div.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().Division));
        Classroom_id.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().Classroom_id));
        Status.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().Status));
        Description.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().Des));
        ObservableList<Schedule> lectures= getSchedule(sid,date);
        ScheduleTable.setItems(lectures);
        return ScheduleTable;
    }

    public static ObservableList<Schedule> getSchedule(String sid, LocalDate date) throws SQLException {
        ObservableList<Schedule> lectures= FXCollections.observableArrayList();
        PreparedStatement StaffSch = conn.prepareStatement("SELECT * FROM \"Schedule\" WHERE \"Staff_id\"=? and \"Date\"=?;");
        StaffSch.setString(1,sid);
        StaffSch.setDate(2, java.sql.Date.valueOf(date));
        ResultSet schedule=StaffSch.executeQuery();
        while (schedule.next()){
            Schedule s=schInfo(schedule);
            if(LocalTime.parse(schedule.getString("Start_Time")).isAfter(LocalTime.now()) || LocalDate.parse(schedule.getString("Date")).isAfter(LocalDate.now())){
                s.Status="Scheduled";
            }else if(LocalTime.parse(schedule.getString("End_Time")).isAfter(LocalTime.now()) && LocalDate.parse(schedule.getString("Date")).isEqual(LocalDate.now())){
                s.Status="Ongoing";
            }else {
                s.Status="Over";
            }
            lectures.add(s);
        }
        return lectures;
    }
}
