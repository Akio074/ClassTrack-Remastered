package org.classtrack;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import static org.classtrack.PsqlConnection.conn;

public class Roles {
        static ArrayList<String> role;

    public static ArrayList<String> getRoleList() throws SQLException {
            ArrayList<String> role=new ArrayList<String>();
            PreparedStatement queryRoles = conn.prepareStatement("SELECT * FROM \"Staff_Roles\";");
            ResultSet Rtype = queryRoles.executeQuery();
            while (Rtype.next()) {
                role.add(Rtype.getString("Role"));
            }
            return role;
        }

        public static ArrayList<String> getRole() throws SQLException {
            role = getRoleList();
            return role;
        }

        public static boolean createRole(String newRole) throws SQLException {
            PreparedStatement createNewRole=conn.prepareStatement("INSERT INTO \"Staff_Roles\" VALUES(?);");
            createNewRole.setString(1,newRole);
            boolean f=createNewRole.executeUpdate()==1;
            createNewRole.close();
            return f;
        }

        public static boolean deleteRole(String delRol) throws SQLException{
            PreparedStatement deleteRole=conn.prepareStatement("DELETE FROM \"Staff_Roles\" WHERE \"Role\"=?");
            deleteRole.setString(1,delRol);
            boolean f=deleteRole.executeUpdate()==1;
            deleteRole.close();
            return f;
        }
}
