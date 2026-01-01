package com.school.dao;

import com.school.db.DatabaseHelper;
import com.school.model.Grade;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class GradeDAO {


    public boolean addOrUpdateGrade(Grade grade) {
        String sql = "INSERT INTO Grades (student_id, lesson_name, midterm, final_exam) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, grade.getStudentId());
            pstmt.setString(2, grade.getLessonName());
            pstmt.setInt(3, grade.getMidterm());
            pstmt.setInt(4, grade.getFinalExam());
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Grade> getGradesByStudentId(int studentId) {
        List<Grade> grades = new ArrayList<>();
        String sql = "SELECT * FROM Grades WHERE student_id = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                grades.add(new Grade(
                        rs.getInt("id"),
                        rs.getInt("student_id"),
                        rs.getString("lesson_name"),
                        rs.getInt("midterm"),
                        rs.getInt("final_exam")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return grades;
    }
}
