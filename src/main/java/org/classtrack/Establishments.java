package org.classtrack;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import static org.classtrack.PsqlConnection.conn;

public class Establishments {
    static ArrayList<String> type;

    public static void getTypeList() throws SQLException {
        ArrayList<String> typeList = new ArrayList<>();
        PreparedStatement querytypes = conn.prepareStatement("SELECT * FROM \"Establishments\";");
        ResultSet Rtype = querytypes.executeQuery();
        while (Rtype.next()) {
            typeList.add(Rtype.getString("Type"));
        }
        type = typeList;
    }

    public static ArrayList<String> getType() throws SQLException {
        getTypeList();
        return type;
    }

    public static boolean createType(String newType) throws SQLException {
        PreparedStatement createNewType =conn.prepareStatement("INSERT INTO \"Establishments\" VALUES(?);");
        createNewType.setString(1,newType);
        boolean f= createNewType.executeUpdate()==1;
        createNewType.close();
        return f;
    }

    public static boolean deleteType(String delType) throws SQLException{
        PreparedStatement deleteType=conn.prepareStatement("DELETE FROM \"Establishments\" WHERE \"Type\"=?");
        deleteType.setString(1,delType);
        boolean f=deleteType.executeUpdate()==1;
        deleteType.close();
        return f;
    }
}
