package org.example.exercise03;

import org.example.connet.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BedDAO {
    public void updateBed(String inputId){
        Connection conn = null;
        PreparedStatement ps = null;

        try{
            conn = DBContext.getConnection();
            String sql = "UPDATE Beds SET bed_status = 'Occupied' where bed_id=" + inputId;
            ps = conn.prepareStatement(sql);
            ps.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                if (ps!=null) ps.close();
            }catch (Exception e){
                e.printStackTrace();
            }
            DBContext.closeConnection(conn);
        }
    }

    public void getAll() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBContext.getConnection();

            String sql = "SELECT * FROM Beds";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getString("bed_id")+ "|" + rs.getString("bed_status")) ;
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            DBContext.closeConnection(conn);
        }
    }
}
