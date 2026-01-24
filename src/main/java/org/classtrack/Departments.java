package org.classtrack;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static org.classtrack.PsqlConnection.conn;

public class Departments {
    protected String Dpt_id,Class,Division,Subject,Staff_id,Dpt_name;

    public static Departments dptInfo(ResultSet r) throws SQLException{
        Departments d=new Departments();
        d.Dpt_id=r.getString("Dpt_id");
        d.Class=r.getString("Class");
        d.Division=r.getString("Division");
        d.Subject=r.getString("Subject");
        d.Staff_id=r.getString("Staff_id");
        d.Dpt_name=r.getString("Dpt_name");
        return d;
    }


    public static int dptCount() throws SQLException {
        PreparedStatement count= conn.prepareStatement("SELECT COUNT(\"Dpt_id\") FROM \"Departments\";");
        ResultSet rcount=count.executeQuery();
        rcount.next();
        return Integer.parseInt(rcount.getString("count"));
    }


    public static Departments[] departmentQuery() throws SQLException {
        int count=dptCount();
        Departments[] departments = new Departments[count];
        PreparedStatement dptInfo =conn.prepareStatement("SELECT * FROM \"Departments\" ORDER BY \"Dpt_id\";");
        ResultSet dptData = dptInfo.executeQuery();
        int i=0;
        while (dptData.next()){
            departments[i]=Departments.dptInfo(dptData);
            i++;
        }
        dptInfo.close();
        return departments;
    }

    public static boolean createDepartment(String DId,String Dpt_name,String Dclass,String DDiv,String DSub,String DStaff_id) throws SQLException {
        PreparedStatement createDepartment=conn.prepareStatement("INSERT INTO \"Departments\" VALUES(?,?,?,?,?,?);");
        createDepartment.setString(1,DId);
        createDepartment.setString(2,Dclass);
        createDepartment.setString(3,DDiv);
        createDepartment.setString(4,DSub);
        createDepartment.setString(5,DStaff_id);
        createDepartment.setString(6,Dpt_name);
        boolean f= createDepartment.executeUpdate()==1;
        createDepartment.close();
        return f;
    }

    public static boolean updateDepartment(String DId,String Dpt_name,String Dclass,String DDiv,String DSub,String DStaff_id,String oldDptID) throws SQLException {
        PreparedStatement updateDepartment=conn.prepareStatement("UPDATE \"Departments\" SET \"Dpt_id\"=?,\"Class\"=?, \"Division\"=?, \"Subject\"=?, \"Staff_id\"=?,\"Dpt_name\"=? WHERE \"Dpt_id\"=?;");
        updateDepartment.setString(1,DId);
        updateDepartment.setString(2,Dclass);
        updateDepartment.setString(3,DDiv);
        updateDepartment.setString(4,DSub);
        updateDepartment.setString(5,DStaff_id);
        updateDepartment.setString(6,Dpt_name);
        updateDepartment.setString(7,oldDptID);
        boolean f= updateDepartment.executeUpdate()==1;
        updateDepartment.close();
        return f;
    }

    public static boolean deleteDepartment(String DptId) throws SQLException {
        PreparedStatement deleteDepartment =conn.prepareStatement("DELETE FROM \"Departments\" WHERE \"Dpt_id\"=?;");
        deleteDepartment.setString(1,DptId);
        boolean f= deleteDepartment.executeUpdate()==1;
        deleteDepartment.close();
        return f;
    }

    public static String[] getStaffDpt(String Stid) throws SQLException{
        PreparedStatement getDptCount=conn.prepareStatement("SELECT COUNT(\"Dpt_id\") FROM \"Departments\" WHERE \"Staff_id\"=?;");
        getDptCount.setString(1,Stid);
        ResultSet DptCount=getDptCount.executeQuery();
        DptCount.next();
        PreparedStatement getDpt=conn.prepareStatement("SELECT \"Dpt_name\" FROM \"Departments\" WHERE \"Staff_id\"=?;");
        getDpt.setString(1,Stid);
        ResultSet dpt=getDpt.executeQuery();
        dpt.next();
        String[] departments = new String[DptCount.getInt("count")];
        int i=0;
        while (dpt.next()){
            departments[i]=dpt.getString("Dpt_name");
            dpt.next();
        }
        return departments;
    }
}
