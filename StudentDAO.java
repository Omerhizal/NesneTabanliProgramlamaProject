package com.school.dao;

import com.school.db.DatabaseHelper;
import com.school.model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class StudentDAO {


    public void addStudent(Student student) throws SQLException {
        String sql = "INSERT INTO Students (" +
                "user_id, name, student_number, school_name, class_name, " +
                "tc_no, birth_date, birth_place, gender, blood_group, " +
                "address, phone, email, city, district, " +
                "father_name, mother_name, parent_phone, " +
                "department, foreign_languages, hobbies, clubs, certificates, bio" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseHelper.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, student.getUserId());
            pstmt.setString(2, student.getName());
            pstmt.setString(3, student.getStudentNumber());
            pstmt.setString(4, student.getSchoolName());
            pstmt.setString(5, student.getClassName());

            pstmt.setString(6, student.getTcNo());
            pstmt.setString(7, student.getBirthDate());
            pstmt.setString(8, student.getBirthPlace());
            pstmt.setString(9, student.getGender());
            pstmt.setString(10, student.getBloodGroup());

            pstmt.setString(11, student.getAddress());
            pstmt.setString(12, student.getPhone());
            pstmt.setString(13, student.getEmail());
            pstmt.setString(14, student.getCity());
            pstmt.setString(15, student.getDistrict());

            pstmt.setString(16, student.getFatherName());
            pstmt.setString(17, student.getMotherName());
            pstmt.setString(18, student.getParentPhone());

            pstmt.setString(19, student.getDepartment());
            pstmt.setString(20, student.getForeignLanguages());
            pstmt.setString(21, student.getHobbies());
            pstmt.setString(22, student.getClubs());
            pstmt.setString(23, student.getCertificates());
            pstmt.setString(24, student.getBio());

            pstmt.executeUpdate();
        }
    }

    public List<Student> getAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM Students"; 
        try (Connection conn = DatabaseHelper.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                students.add(mapResultSetToStudent(rs));
            }
        }
        return students;
    }

    public Student getStudentByUserId(int userId) throws SQLException {
        String sql = "SELECT * FROM Students WHERE user_id = ?";
        try (Connection conn = DatabaseHelper.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToStudent(rs);
                }
            }
        }
        return null;
    }

  
    public void updateStudent(Student student) throws SQLException {
        String sql = "UPDATE Students SET " +
                "name=?, student_number=?, school_name=?, class_name=?, " +
                "tc_no=?, birth_date=?, birth_place=?, gender=?, blood_group=?, " +
                "address=?, phone=?, email=?, city=?, district=?, " +
                "father_name=?, mother_name=?, parent_phone=?, " +
                "department=?, foreign_languages=?, hobbies=?, clubs=?, certificates=?, bio=? " +
                "WHERE id=?";

        try (Connection conn = DatabaseHelper.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getStudentNumber());
            pstmt.setString(3, student.getSchoolName());
            pstmt.setString(4, student.getClassName());

            pstmt.setString(5, student.getTcNo());
            pstmt.setString(6, student.getBirthDate());
            pstmt.setString(7, student.getBirthPlace());
            pstmt.setString(8, student.getGender());
            pstmt.setString(9, student.getBloodGroup());

            pstmt.setString(10, student.getAddress());
            pstmt.setString(11, student.getPhone());
            pstmt.setString(12, student.getEmail());
            pstmt.setString(13, student.getCity());
            pstmt.setString(14, student.getDistrict());

            pstmt.setString(15, student.getFatherName());
            pstmt.setString(16, student.getMotherName());
            pstmt.setString(17, student.getParentPhone());

            pstmt.setString(18, student.getDepartment());
            pstmt.setString(19, student.getForeignLanguages());
            pstmt.setString(20, student.getHobbies());
            pstmt.setString(21, student.getClubs());
            pstmt.setString(22, student.getCertificates());
            pstmt.setString(23, student.getBio());

            pstmt.setInt(24, student.getId());

            pstmt.executeUpdate();
        }
    }


    public void deleteStudent(int studentId) throws SQLException {
        String sql = "DELETE FROM Students WHERE id=?";
        try (Connection conn = DatabaseHelper.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            pstmt.executeUpdate();
        }
    }

    private Student mapResultSetToStudent(ResultSet rs) throws SQLException {
        String schoolName = rs.getString("school_name");
        if (schoolName == null)
            schoolName = "Atatürk Anadolu Lisesi";

        return new Student(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getString("name"),
                rs.getString("student_number"),
                rs.getString("tc_no"),
                rs.getString("birth_date"),
                rs.getString("birth_place"),
                rs.getString("gender"),
                rs.getString("blood_group"),
                rs.getString("address"),
                rs.getString("phone"),
                rs.getString("email"),
                rs.getString("city"),
                rs.getString("district"),
                rs.getString("father_name"),
                rs.getString("mother_name"),
                rs.getString("parent_phone"),
                schoolName,
                rs.getString("class_name"),
                rs.getString("department"),
                rs.getString("foreign_languages"),
                rs.getString("hobbies"),
                rs.getString("clubs"),
                rs.getString("certificates"),
                rs.getString("bio"));
    }
}
