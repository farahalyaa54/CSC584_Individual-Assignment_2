

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author HP
 */

package com.profile;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProfileDB {

    private Connection conn;

    public ProfileDB() {
        try {
            String url = "jdbc:derby://localhost:1527/StudentProfilesDB";
            String user = "app";
            String password = "app";

            conn = DriverManager.getConnection(url, user, password);

            System.out.println("Database connected successfully!");

        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }
    }

    public boolean insertProfile(ProfileBean profile) {

        String sql = "INSERT INTO Profile VALUES (?, ?, ?, ?, ?, ?)";

        try {
            if (conn == null) {
                return false;
            }

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, profile.getStudentID());
            ps.setString(2, profile.getName());
            ps.setString(3, profile.getProgramme());
            ps.setString(4, profile.getEmail());
            ps.setString(5, profile.getHobbies());
            ps.setString(6, profile.getIntroduction());

            ps.executeUpdate();
            ps.close();

            return true;

        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<ProfileBean> getAllProfiles() {

        ArrayList<ProfileBean> profileList = new ArrayList<ProfileBean>();

        String sql = "SELECT * FROM Profile";

        try {
            if (conn == null) {
                return profileList;
            }

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                ProfileBean profile = new ProfileBean();

                profile.setStudentID(rs.getString("studentID"));
                profile.setName(rs.getString("name"));
                profile.setProgramme(rs.getString("programme"));
                profile.setEmail(rs.getString("email"));
                profile.setHobbies(rs.getString("hobbies"));
                profile.setIntroduction(rs.getString("introduction"));

                profileList.add(profile);
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            System.out.println("Retrieve failed: " + e.getMessage());
        }

        return profileList;
    }
    
    public ProfileBean getProfileByID(String studentID) {

        String sql = "SELECT * FROM Profile WHERE studentID = ?";

        try {
            if (conn == null) {
                return null;
            }

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, studentID);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                ProfileBean profile = new ProfileBean();

                profile.setStudentID(rs.getString("studentID"));
                profile.setName(rs.getString("name"));
                profile.setProgramme(rs.getString("programme"));
                profile.setEmail(rs.getString("email"));
                profile.setHobbies(rs.getString("hobbies"));
                profile.setIntroduction(rs.getString("introduction"));

                rs.close();
                ps.close();

                return profile;
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            System.out.println("Find profile failed: " + e.getMessage());
        }

        return null;
    }

    public ArrayList<ProfileBean> searchProfiles(String keyword) {

        ArrayList<ProfileBean> profileList = new ArrayList<ProfileBean>();

        String sql = "SELECT * FROM Profile WHERE studentID LIKE ? OR name LIKE ?";

        try {
            if (conn == null) {
                return profileList;
            }

            PreparedStatement ps = conn.prepareStatement(sql);

            String searchKeyword = "%" + keyword + "%";

            ps.setString(1, searchKeyword);
            ps.setString(2, searchKeyword);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                ProfileBean profile = new ProfileBean();

                profile.setStudentID(rs.getString("studentID"));
                profile.setName(rs.getString("name"));
                profile.setProgramme(rs.getString("programme"));
                profile.setEmail(rs.getString("email"));
                profile.setHobbies(rs.getString("hobbies"));
                profile.setIntroduction(rs.getString("introduction"));

                profileList.add(profile);
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            System.out.println("Search failed: " + e.getMessage());
        }

        return profileList;
    }

    public boolean updateProfile(ProfileBean profile, String oldStudentID) {

        String sql = "UPDATE Profile SET studentID = ?, name = ?, programme = ?, email = ?, hobbies = ?, introduction = ? WHERE studentID = ?";

        try {
            if (conn == null) {
                return false;
            }

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, profile.getStudentID());
            ps.setString(2, profile.getName());
            ps.setString(3, profile.getProgramme());
            ps.setString(4, profile.getEmail());
            ps.setString(5, profile.getHobbies());
            ps.setString(6, profile.getIntroduction());
            ps.setString(7, oldStudentID);

            int result = ps.executeUpdate();
            ps.close();

            return result > 0;

        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteProfile(String studentID) {

        String sql = "DELETE FROM Profile WHERE studentID = ?";

        try {
            if (conn == null) {
                return false;
            }

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, studentID);

            int result = ps.executeUpdate();
            ps.close();

            return result > 0;

        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
            return false;
        }
    }
    
}
