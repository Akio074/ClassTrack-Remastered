package org.classtrack;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;

import static org.classtrack.PsqlConnection.conn;

/*
    variables:-
    Staff_id
    name
    passwd
    role
    address
    education
    mail
    contact
    gender
    salary
    date_of_birth
    date_joined

    function:-
    staffCount
    createStaffMember
    deleteStaffMember
    login
    logout
 */
public class StaffMember {
    protected String staff_id;
    protected String name;
    protected String passwd;
    protected String role;
    protected String address;
    protected String education;
    protected String mail;
    protected String contact;
    protected String gender;
    protected String[] department;
    protected BigDecimal salary;
    protected Date date_of_birth,date_joined;

    
    //StaffInfo
    public static StaffMember staffInfo(ResultSet r) throws SQLException{
        StaffMember s=new StaffMember();
        s.staff_id=r.getString("Staff_id");
        s.passwd=r.getString("password");
        s.role=r.getString("role");
        s.name=r.getString("Name");
        s.date_of_birth=r.getDate("date_of_birth");
        s.address=r.getString("address");
        String sal=r.getString("salary");
        s.salary=new BigDecimal(sal.replaceAll("[^0-9.]",""));
        s.date_joined=r.getDate("Date_of_Joining");
        s.education=r.getString("education");
        s.gender=r.getString("gender");
        s.mail=r.getString("mail");
        s.contact=r.getString("contact");
        s.department=Departments.getStaffDpt(s.staff_id);
        return s;
    }
    //Staff Count
    public static int staffCount() throws SQLException {
        PreparedStatement count= conn.prepareStatement("SELECT COUNT(\"Staff_id\") FROM \"Staff_Member\";");
        ResultSet rcount=count.executeQuery();
        rcount.next();
        return Integer.parseInt(rcount.getString("count"));
    }

    //get Staff Member Information
    public static StaffMember getStaffInfo(String staff_id) throws SQLException {
        PreparedStatement getInfo=conn.prepareStatement("SELECT * FROM \"Staff_Member\" WHERE \"Staff_id\"=?;");
        getInfo.setString(1,staff_id);
        ResultSet info=getInfo.executeQuery();
        info.next();
        return staffInfo(info);
    }

    //CreateStaffMumber
    public static boolean createStaffMember(String Staff_id,String name,String passwd, String role,LocalDate date_of_birth,String address,String Salary,LocalDate date_joined,String edu,String gender,String mail,String contact) throws SQLException {
        PreparedStatement createStaffMember =conn.prepareStatement("INSERT INTO \"Staff_Member\" VALUES(?,?,?,?,?,?,?,?,?,?,?,?);");
        createStaffMember.setString(1,Staff_id);
        createStaffMember.setString(2,name);
        createStaffMember.setString(3,passwd);
        createStaffMember.setString(4,role);
        createStaffMember.setDate(5,Date.valueOf(date_of_birth));
        createStaffMember.setString(6,address);
        createStaffMember.setBigDecimal(7,new BigDecimal(Salary.replaceAll("[^0-9.]","")));
        createStaffMember.setDate(8,Date.valueOf(date_joined));
        createStaffMember.setString(9,edu);
        createStaffMember.setString(10,gender);
        createStaffMember.setString(11,mail);
        createStaffMember.setBigDecimal(12,new BigDecimal(contact));
        boolean f= createStaffMember.executeUpdate()==1;
        createStaffMember.close();
        return f;
    }

    //UpdateStaffMember
    public static boolean updateStaffMember(String Staff_id,String NS_id,String name,String passwd, String role,LocalDate date_of_birth,String address,String Salary,LocalDate date_joined,String edu,String gender,String mail,String contact) throws SQLException {
        PreparedStatement updateStaffMember =conn.prepareStatement("UPDATE \"Staff_Member\" SET \"Staff_id\"=?,\"Name\"=?,\"Password\"=?,\"Role\"=?,\"Date_of_Birth\"=?,\"Address\"=?,\"Salary\"=?,\"Date_of_Joining\"=?,\"Education\"=?,\"Gender\"=?,\"Mail\"=?,\"Contact\"=? WHERE \"Staff_id\"=?;");
        updateStaffMember.setString(1,NS_id);
        updateStaffMember.setString(2,name);
        updateStaffMember.setString(3,passwd);
        updateStaffMember.setString(4,role);
        updateStaffMember.setDate(5,Date.valueOf(date_of_birth));
        updateStaffMember.setString(6,address);
        updateStaffMember.setBigDecimal(7,new BigDecimal(Salary.replaceAll("[^0-9.]","")));
        updateStaffMember.setDate(8,Date.valueOf(date_joined));
        updateStaffMember.setString(9,edu);
        updateStaffMember.setString(10,gender);
        updateStaffMember.setString(11,mail);
        updateStaffMember.setBigDecimal(12,new BigDecimal(contact));
        updateStaffMember.setString(13,Staff_id);
        boolean f=updateStaffMember.executeUpdate()==1;
        updateStaffMember.close();
        return f;
    }

    public static StaffMember[] staffQuery() throws SQLException {
        int count=staffCount();
        StaffMember[] staffmembers = new StaffMember[count];
        PreparedStatement staffInfo =conn.prepareStatement("SELECT * FROM \"Staff_Member\" ORDER BY \"Staff_id\";");
        ResultSet staffData = staffInfo.executeQuery();
        int i=0;
        while (staffData.next()){
            staffmembers[i]=StaffMember.staffInfo(staffData);
            i++;
        }
        staffInfo.close();
        return staffmembers;
    }

    //DeleteStaffMember
    public static boolean deleteStaffMember(String Staff_id) throws SQLException {
        PreparedStatement deleteClass =conn.prepareStatement("DELETE FROM \"Staff_Member\" WHERE \"Staff_id\"=?;");
        deleteClass.setString(1,Staff_id);
        boolean f=deleteClass.executeUpdate()==1;
        deleteClass.close();
        return f;
    }

    public static boolean staffStatus(String sid, LocalDate date, LocalTime StartT) throws SQLException {
        PreparedStatement StatusQuery=conn.prepareStatement("SELECT \"End_Time\" FROM \"Schedule\" WHERE \"Staff_id\" = ? and \"Date\"=? and \"Start_Time\"<=? ORDER BY \"End_Time\" desc;");
        StatusQuery.setString(1,sid);
        StatusQuery.setDate(2,Date.valueOf(date));
        StatusQuery.setTime(3, Time.valueOf(StartT));
        ResultSet times=StatusQuery.executeQuery();
        if(times.next()) {
            LocalTime end = LocalTime.parse(times.getString("End_Time"));
            return end.isBefore(StartT);
        }else {
            return true;
        }
    }


}
