package com.cms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import com.cms.model.Complaint;
import com.cms.db.DBConnection;

public class ComplaintDAO {
	public void addComplaint(Complaint c) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO complaints(name, issue) VALUES (?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, c.getName());
            ps.setString(2, c.getIssue());

            ps.executeUpdate();

            System.out.println("Complaint Added Successfully!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
