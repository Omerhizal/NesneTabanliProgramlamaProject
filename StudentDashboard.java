package com.school.gui;

import com.school.dao.GradeDAO;
import com.school.model.Grade;
import com.school.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentDashboard extends JFrame {
    private Student student;
    private GradeDAO gradeDAO;
    private JTable gradeTable;
    private DefaultTableModel gradeTableModel;

    public StudentDashboard(Student student) {
        this.student = student;
        this.gradeDAO = new GradeDAO();

        setTitle("Öğrenci Paneli - " + student.getName());
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JTabbedPane tabbedPane = new JTabbedPane();

        JPanel profilePanel = new JPanel(new BorderLayout());
        JLabel lblProfile = new JLabel();
        if (student != null) {
            lblProfile.setText("<html><div style='padding:10px; font-size:11px'>" +
                    "<h2>" + student.getName() + "</h2>" +
                    "<b>Okul No:</b> " + student.getStudentNumber() + "<br>" +
                    "<b>Sınıf/Bölüm:</b> " + student.getClassName() + " / " + safe(student.getDepartment()) + "<br>" +
                    "<b>Okul:</b> " + student.getSchoolName() + "<br><br>" +
                    "<b>TC No:</b> " + safe(student.getTcNo()) + "<br>" +
                    "<b>Doğum:</b> " + safe(student.getBirthDate()) + " (" + safe(student.getGender()) + ")<br>" +
                    "<b>Adres:</b> " + safe(student.getAddress()) + " (" + safe(student.getCity()) + "/"
                    + safe(student.getDistrict()) + ")<br>" +
                    "<b>İletişim:</b> " + safe(student.getPhone()) + " | " + safe(student.getEmail()) +
                    "</div></html>");
        }
        profilePanel.add(lblProfile, BorderLayout.NORTH);
        tabbedPane.addTab("Profil & Kimlik", profilePanel);

        JPanel familyPanel = new JPanel(new BorderLayout());
        JLabel lblFamily = new JLabel();
        if (student != null) {
            lblFamily.setText("<html><div style='padding:10px; font-size:12px'>" +
                    "<b>Baba Adı:</b> " + safe(student.getFatherName()) + "<br>" +
                    "<b>Anne Adı:</b> " + safe(student.getMotherName()) + "<br>" +
                    "<b>Veli Telefon:</b> " + safe(student.getParentPhone()) +
                    "</div></html>");
        }
        familyPanel.add(lblFamily, BorderLayout.NORTH);
        tabbedPane.addTab("Aile Bilgileri", familyPanel);

        JPanel cvPanel = new JPanel(new BorderLayout());
        JLabel lblCv = new JLabel();
        if (student != null) {
            lblCv.setText("<html><div style='padding:10px; font-size:11px'>" +
                    "<b>Yabancı Diller:</b> " + safe(student.getForeignLanguages()) + "<br><br>" +
                    "<b>Hobiler:</b> " + safe(student.getHobbies()) + "<br><br>" +
                    "<b>Kulüpler:</b> " + safe(student.getClubs()) + "<br><br>" +
                    "<b>Sertifikalar:</b> " + safe(student.getCertificates()) + "<br><br>" +
                    "<b>Biyografi:</b> <i>" + safe(student.getBio()) + "</i>" +
                    "</div></html>");
        }
        cvPanel.add(lblCv, BorderLayout.NORTH);
        tabbedPane.addTab("CV & Özgeçmiş", cvPanel);

        add(tabbedPane, BorderLayout.NORTH);

        String[] columns = { "Ders", "Vize", "Final", "Ortalama", "Durum" };
        gradeTableModel = new DefaultTableModel(columns, 0);
        gradeTable = new JTable(gradeTableModel);

        loadGrades();

        add(new JScrollPane(gradeTable), BorderLayout.CENTER);

        JButton logoutButton = new JButton("Çıkış Yap");
        logoutButton.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(logoutButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadGrades() {
        gradeTableModel.setRowCount(0);
        List<Grade> grades = gradeDAO.getGradesByStudentId(student.getId());
        for (Grade g : grades) {
            double avg = g.getAverage();
            String status = avg >= 50 ? "Geçti" : "Kaldı";
            gradeTableModel.addRow(new Object[] {
                    g.getLessonName(),
                    g.getMidterm(),
                    g.getFinalExam(),
                    String.format("%.2f", avg),
                    status
            });
        }
    }

    private String safe(String s) {
        return s == null ? "-" : s;
    }
}
