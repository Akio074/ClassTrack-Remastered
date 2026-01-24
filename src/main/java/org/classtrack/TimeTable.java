package org.classtrack;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import static org.classtrack.PsqlConnection.conn;

public class TimeTable {
    protected String staff_id, MondaySubject, MondayClassroom, TuesdaySubject, TuesdayClassroom, WednesdaySubject, WednesdayClassroom, ThursdaySubject, ThursdayClassroom, FridaySubject, FridayClassroom, SaturdaySubject, SaturdayClassroom;
    protected Time Start_Time, End_Time;

    public static TimeTable timeTableInfo(ResultSet r) throws SQLException {
        TimeTable t = new TimeTable();
        switch (r.getString("Day")) {
            case "Monday":
                t.MondaySubject = r.getString("Subject");
                t.MondayClassroom = r.getString("Classroom_id");
                break;
            case "Tuesday":
                t.TuesdaySubject = r.getString("Subject");
                t.TuesdayClassroom = r.getString("Classroom_id");
                break;
            case "Wednesday":
                t.WednesdaySubject = r.getString("Subject");
                t.WednesdayClassroom = r.getString("Classroom_id");
                break;
            case "Thursday":
                t.ThursdaySubject = r.getString("Subject");
                t.ThursdayClassroom = r.getString("Classroom_id");
                break;
            case "Friday":
                t.FridaySubject = r.getString("Subject");
                t.FridayClassroom = r.getString("Classroom_id");
                break;
            case "Saturday":
                t.SaturdaySubject = r.getString("Subject");
                t.SaturdayClassroom = r.getString("Classroom_id");
                break;
        }
        t.Start_Time = r.getTime("Start_Time");
        t.End_Time = r.getTime("End_Time");
        t.staff_id = r.getString("Staff_id");
        return t;
    }



    public static boolean createTimeTable(String staff_id, String day, LocalTime sTime,LocalTime eTime,String subject,String classroom) throws SQLException {
        PreparedStatement createTimeTable=conn.prepareStatement("insert into \"TimeTable\" values('01','Monday','8:30','9:30','Android Development','A2');");
        createTimeTable.setString(1,staff_id);
        createTimeTable.setString(2,day);
        createTimeTable.setTime(3,Time.valueOf(sTime));
        createTimeTable.setTime(4,Time.valueOf(eTime));
        createTimeTable.setString(5,subject);
        createTimeTable.setString(6,classroom);
        return createTimeTable.executeUpdate()==1;
    }

    public static boolean updateTimeTable(String oStaff_id,String oDay,LocalTime oStart_Time,LocalTime oEnd_Time,String staff_id, String day, LocalTime sTime,LocalTime eTime,String subject,String classroom) throws SQLException {
        PreparedStatement updateTimeTable=conn.prepareStatement("UPDATE \"TimeTable\" SET \"Staff_id\"=?,\"Day\"=?,\"Start_Time\"=?,\"End_Time\"=?,\"Subject\"=?,\"Classroom_id\"=? WHERE \"Staff_id\"=? AND \"Day\"=? AND \"Start_Time\"=? AND \"End_Time\"=?;");
        updateTimeTable.setString(1,staff_id);
        updateTimeTable.setString(2,day);
        updateTimeTable.setTime(3,Time.valueOf(sTime));
        updateTimeTable.setTime(4,Time.valueOf(eTime));
        updateTimeTable.setString(5,subject);
        updateTimeTable.setString(6,classroom);
        updateTimeTable.setString(7,oStaff_id);
        updateTimeTable.setString(8,oDay);
        updateTimeTable.setTime(9,Time.valueOf(oStart_Time));
        updateTimeTable.setTime(10,Time.valueOf(oEnd_Time));
        return updateTimeTable.executeUpdate() == 1;
    }

    public static boolean deleteTimeTable(String staff_id, String day, LocalTime sTime,LocalTime eTime) throws SQLException {
        PreparedStatement deleteTimeTable=conn.prepareStatement("DELETE FROM \"TimeTable\" WHERE \"Staff_id\"=? AND \"Day\"=? AND \"Start_Time\"=? AND \"End_Time\"=?;");
        deleteTimeTable.setString(1,staff_id);
        deleteTimeTable.setString(2,day);
        deleteTimeTable.setTime(3,Time.valueOf(sTime));
        deleteTimeTable.setTime(4,Time.valueOf(eTime));
        return deleteTimeTable.executeUpdate() == 1;
    }
    
    public static TimeTable timeTableInfo(ResultSet r,TimeTable t) throws SQLException {
        switch (r.getString("Day")) {
            case "Monday":
                t.MondaySubject = r.getString("Subject");
                t.MondayClassroom = r.getString("Classroom_id");
                break;
            case "Tuesday":
                t.TuesdaySubject = r.getString("Subject");
                t.TuesdayClassroom = r.getString("Classroom_id");
                break;
            case "Wednesday":
                t.WednesdaySubject = r.getString("Subject");
                t.WednesdayClassroom = r.getString("Classroom_id");
                break;
            case "Thursday":
                t.ThursdaySubject = r.getString("Subject");
                t.ThursdayClassroom = r.getString("Classroom_id");
                break;
            case "Friday":
                t.FridaySubject = r.getString("Subject");
                t.FridayClassroom = r.getString("Classroom_id");
                break;
            case "Saturday":
                t.SaturdaySubject = r.getString("Subject");
                t.SaturdayClassroom = r.getString("Classroom_id");
                break;
        }
        return t;
    }

    public static ScrollPane getTimeTable(String sid) throws SQLException {
        TableView<TimeTable> ScheduleTable = new TableView<>();
        TableColumn<TimeTable, String> sTime = new TableColumn<>("Time");
        TableColumn<TimeTable, String> Start_Time = new TableColumn<>("Start Time");
        Start_Time.setPrefWidth(173);
        TableColumn<TimeTable, String> End_Time = new TableColumn<>("End Time");
        End_Time.setPrefWidth(173);
        sTime.getColumns().addAll(Start_Time, End_Time);
        TableColumn<TimeTable, String> Monday = new TableColumn<>("Monday");
        TableColumn<TimeTable, String> SubjectMonday = new TableColumn<>("Subject");
        SubjectMonday.setPrefWidth(173);
        TableColumn<TimeTable, String> ClassroomMonday = new TableColumn<>("Classroom");
        ClassroomMonday.setPrefWidth(173);
        Monday.getColumns().addAll(SubjectMonday, ClassroomMonday);
        TableColumn<TimeTable, String> Tuesday = new TableColumn<>("Tuesday");
        TableColumn<TimeTable, String> SubjectTuesday = new TableColumn<>("Subject");
        SubjectTuesday.setPrefWidth(173);
        TableColumn<TimeTable, String> ClassroomTuesday = new TableColumn<>("Classroom");
        ClassroomTuesday.setPrefWidth(173);
        Tuesday.getColumns().addAll(SubjectTuesday, ClassroomTuesday);
        TableColumn<TimeTable, String> Wednesday = new TableColumn<>("Wednesday");
        Wednesday.setPrefWidth(173);
        TableColumn<TimeTable, String> SubjectWednesday = new TableColumn<>("Subject");
        SubjectWednesday.setPrefWidth(173);
        TableColumn<TimeTable, String> ClassroomWednesday = new TableColumn<>("Classroom");
        ClassroomWednesday.setPrefWidth(173);
        Wednesday.getColumns().addAll(SubjectWednesday, ClassroomWednesday);
        TableColumn<TimeTable, String> Thursday = new TableColumn<>("Thursday");
        TableColumn<TimeTable, String> SubjectThursday = new TableColumn<>("Subject");
        SubjectThursday.setPrefWidth(173);
        TableColumn<TimeTable, String> ClassroomThursday = new TableColumn<>("Classroom");
        ClassroomThursday.setPrefWidth(173);
        Thursday.getColumns().addAll(SubjectThursday, ClassroomThursday);
        TableColumn<TimeTable, String> Friday = new TableColumn<>("Friday");
        TableColumn<TimeTable, String> SubjectFriday = new TableColumn<>("Subject");
        SubjectFriday.setPrefWidth(173);
        TableColumn<TimeTable, String> ClassroomFriday = new TableColumn<>("Classroom");
        ClassroomFriday.setPrefWidth(173);
        Friday.getColumns().addAll(SubjectFriday, ClassroomFriday);
        TableColumn<TimeTable, String> Saturday = new TableColumn<>("Saturday");
        TableColumn<TimeTable, String> SubjectSaturday = new TableColumn<>("Subject");
        SubjectSaturday.setPrefWidth(173);
        TableColumn<TimeTable, String> ClassroomSaturday = new TableColumn<>("Classroom");
        ClassroomSaturday.setPrefWidth(173);
        Saturday.getColumns().addAll(SubjectSaturday, ClassroomSaturday);
        ScheduleTable.getColumns().addAll(sTime, Monday, Tuesday, Wednesday, Thursday, Friday, Saturday);
        Start_Time.setCellValueFactory(cellData -> {
            String time = cellData.getValue().Start_Time.toLocalTime().format(DateTimeFormatter.ofPattern("hh:mm a"));
            return new SimpleStringProperty(time);
        });
        End_Time.setCellValueFactory(cellData -> {
            String time = cellData.getValue().End_Time.toLocalTime().format(DateTimeFormatter.ofPattern("hh:mm a"));
            return new SimpleStringProperty(time);
        });
        SubjectMonday.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().MondaySubject));
        SubjectTuesday.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().TuesdaySubject));
        SubjectWednesday.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().WednesdaySubject));
        SubjectThursday.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().ThursdaySubject));
        SubjectFriday.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().FridaySubject));
        SubjectSaturday.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().SaturdaySubject));
        ClassroomMonday.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().MondayClassroom));
        ClassroomTuesday.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().TuesdayClassroom));
        ClassroomWednesday.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().WednesdayClassroom));
        ClassroomThursday.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().ThursdayClassroom));
        ClassroomFriday.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().FridayClassroom));
        ClassroomSaturday.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().SaturdayClassroom));
        ObservableList<TimeTable> lectures = getSchedule(sid);
        ScheduleTable.setItems(lectures);
        ScheduleTable.getStyleClass().add("Tables");
        return new ScrollPane(ScheduleTable);
    }

    public static ObservableList<TimeTable> getSchedule(String sid) throws SQLException {
        ObservableList<TimeTable> lectures = FXCollections.observableArrayList();
        PreparedStatement StaffSch = conn.prepareStatement("SELECT * FROM \"TimeTable\" WHERE \"Staff_id\"=? ORDER BY \"Start_Time\";");
        StaffSch.setString(1, sid);
        ResultSet timetable = StaffSch.executeQuery();
        timetable.next();
        TimeTable t=timeTableInfo(timetable);
        while (timetable.next()) {
            if(t.Start_Time.equals(timetable.getTime("Start_Time"))){
                t=timeTableInfo(timetable,t);
            }else {
                lectures.add(t);
                t = timeTableInfo(timetable);
            }
        }
        lectures.add(t);
        return lectures;
    }
}
