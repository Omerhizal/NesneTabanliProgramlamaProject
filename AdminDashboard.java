package com.school.gui;

import com.school.dao.GradeDAO;
import com.school.dao.StudentDAO;
import com.school.dao.UserDAO;
import com.school.model.Grade;
import com.school.model.Student;
import com.school.model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import java.sql.SQLException; // Eksik import eklendi


public class AdminDashboard extends JFrame {
    private JTabbedPane tabbedPane;
    private JPanel studentPanel, gradePanel;
    private JTable studentTable;
    private DefaultTableModel studentTableModel;
    private StudentDAO studentDAO;
    private UserDAO userDAO;
    private GradeDAO gradeDAO;

    private JComboBox<StudentItem> studentComboBox;

    public AdminDashboard() {
        studentDAO = new StudentDAO();
        userDAO = new UserDAO();
        gradeDAO = new GradeDAO();

        setTitle("Admin Paneli");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setLocationRelativeTo(null);

        tabbedPane = new JTabbedPane();

        createStudentPanel();
        createGradePanel(); 

        tabbedPane.addTab("Öğrenci İşlemleri", studentPanel);
        tabbedPane.addTab("Not Girişi", gradePanel);

        add(tabbedPane);

        loadStudents();
    }

    private void createStudentPanel() {
        studentPanel = new JPanel(new BorderLayout());

        String[] columnNames = { "ID", "Ad Soyad", "Okul No", "Sınıf", "Okul", "Ana Baba" };
        studentTableModel = new DefaultTableModel(columnNames, 0);
        studentTable = new JTable(studentTableModel);
        JScrollPane scrollPane = new JScrollPane(studentTable);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setBorder(BorderFactory.createTitledBorder("Yeni Öğrenci Ekle"));
        JPanel personalPanel = new JPanel(new GridLayout(6, 4, 10, 10));
        JTextField txtUsername = new JTextField();
        JPasswordField txtPassword = new JPasswordField();
        JTextField txtName = new JTextField();
        JTextField txtTcNo = new JTextField();
        JTextField txtBirthDate = new JTextField();
        String[] genders = { "Erkek", "Kadın" };
        JComboBox<String> cmbGender = new JComboBox<>(genders);

        JTextField txtSchoolName = new JTextField("Atatürk Anadolu Lisesi");
        JTextField txtStudentNumber = new JTextField();
        JTextField txtClassName = new JTextField();
        String[] depts = { "Sayısal", "Eşit Ağırlık", "Sözel", "Dil", "Bilişim" };
        JComboBox<String> cmbDept = new JComboBox<>(depts);

        personalPanel.add(new JLabel("Kullanıcı Adı:"));
        personalPanel.add(txtUsername);
        personalPanel.add(new JLabel("Şifre:"));
        personalPanel.add(txtPassword);
        personalPanel.add(new JLabel("Ad Soyad:"));
        personalPanel.add(txtName);
        personalPanel.add(new JLabel("TC Kimlik No:"));
        personalPanel.add(txtTcNo);
        personalPanel.add(new JLabel("Doğum Tarihi:"));
        personalPanel.add(txtBirthDate);
        personalPanel.add(new JLabel("Cinsiyet:"));
        personalPanel.add(cmbGender);

        personalPanel.add(new JLabel("Okul Adı:"));
        personalPanel.add(txtSchoolName);
        personalPanel.add(new JLabel("Okul No:"));
        personalPanel.add(txtStudentNumber);
        personalPanel.add(new JLabel("Sınıfı:"));
        personalPanel.add(txtClassName);
        personalPanel.add(new JLabel("Bölüm:"));
        personalPanel.add(cmbDept);

        tabbedPane.addTab("Kişisel & Okul", personalPanel);
        JPanel contactPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        JPanel studentContactGroup = new JPanel(new GridLayout(6, 2, 5, 5));
        studentContactGroup.setBorder(BorderFactory.createTitledBorder("Öğrenci İletişim Bilgileri"));

        JTextField txtPhone = new JTextField();
        JTextField txtEmail = new JTextField();
        JTextField txtCity = new JTextField();
        JTextField txtDistrict = new JTextField();
        JTextArea txtAddressArea = new JTextArea(3, 20); 
        txtAddressArea.setLineWrap(true);
        JScrollPane scrollAddress = new JScrollPane(txtAddressArea);
        JTextField txtAddress = new JTextField();

        studentContactGroup.add(new JLabel("Öğrenci Tel:"));
        studentContactGroup.add(txtPhone);
        studentContactGroup.add(new JLabel("E-posta:"));
        studentContactGroup.add(txtEmail);
        studentContactGroup.add(new JLabel("İl:"));
        studentContactGroup.add(txtCity);
        studentContactGroup.add(new JLabel("İlçe:"));
        studentContactGroup.add(txtDistrict);
        studentContactGroup.add(new JLabel("Adres:"));
        studentContactGroup.add(txtAddress);

        studentContactGroup.add(new JLabel(""));
        studentContactGroup.add(new JLabel(""));

        JPanel parentContactGroup = new JPanel(new GridLayout(6, 2, 5, 5));
        parentContactGroup.setBorder(BorderFactory.createTitledBorder("Veli Bilgileri"));

        JTextField txtFather = new JTextField();
        JTextField txtMother = new JTextField();
        JTextField txtParentPhone = new JTextField();

        parentContactGroup.add(new JLabel("Baba Adı:"));
        parentContactGroup.add(txtFather);
        parentContactGroup.add(new JLabel("Anne Adı:"));
        parentContactGroup.add(txtMother);
        parentContactGroup.add(new JLabel("Veli Tel:"));
        parentContactGroup.add(txtParentPhone);
        // Kalan boşluklar
        parentContactGroup.add(new JLabel(""));
        parentContactGroup.add(new JLabel(""));
        parentContactGroup.add(new JLabel(""));
        parentContactGroup.add(new JLabel(""));
        parentContactGroup.add(new JLabel(""));
        parentContactGroup.add(new JLabel(""));

        contactPanel.add(studentContactGroup);
        contactPanel.add(parentContactGroup);


        JPanel cvPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        JTextField txtLang = new JTextField();
        JTextField txtHobbies = new JTextField();
        JTextField txtClubs = new JTextField();
        JTextField txtCerts = new JTextField();
        JTextArea txtBio = new JTextArea(3, 20);

        cvPanel.add(new JLabel("Yabancı Diller:"));
        cvPanel.add(txtLang);
        cvPanel.add(new JLabel("Hobiler:"));
        cvPanel.add(txtHobbies);
        cvPanel.add(new JLabel("Kulüpler:"));
        cvPanel.add(txtClubs);
        cvPanel.add(new JLabel("Sertifikalar:"));
        cvPanel.add(txtCerts);
        cvPanel.add(new JLabel("Kısa Biyografi:"));
        cvPanel.add(new JScrollPane(txtBio));

        tabbedPane.addTab("CV & Biyografi", cvPanel);

        JPanel topContainer = new JPanel(new BorderLayout());
        topContainer.add(tabbedPane, BorderLayout.CENTER);
        topContainer.setPreferredSize(new Dimension(800, 350));

        studentPanel.add(topContainer, BorderLayout.NORTH);


        studentPanel.add(scrollPane, BorderLayout.CENTER);

        JButton btnAdd = new JButton("Kaydet (Ekle)");
        JButton btnUpdate = new JButton("Güncelle");
        JButton btnDelete = new JButton("Sil");
        JButton btnClear = new JButton("Formu Temizle");

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnAdd);
        bottomPanel.add(btnUpdate);
        bottomPanel.add(btnDelete);
        bottomPanel.add(btnClear);

      
        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        SwingUtilities.invokeLater(() -> getRootPane().setDefaultButton(btnAdd));


        java.awt.event.KeyAdapter numericOnly = new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
                    e.consume(); 
                }
            }
        };

        txtTcNo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
                    e.consume();
                }
                if (txtTcNo.getText().length() >= 11 && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
                    e.consume();
                }
            }
        });

        txtPhone.addKeyListener(numericOnly);
        txtParentPhone.addKeyListener(numericOnly);
        txtStudentNumber.addKeyListener(numericOnly);

        txtBirthDate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent e) {
                char c = e.getKeyChar();

                if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
                    e.consume();
                    return;
                }

                if (c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
                    String text = txtBirthDate.getText();

                    if (text.length() >= 10) {
                        e.consume();
                        return;
                    }

                    if (text.length() == 2 || text.length() == 5) {
                        txtBirthDate.setText(text + "/");
                    }
                }
            }
        });
 
        studentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && studentTable.getSelectedRow() != -1) {
                int selectedRow = studentTable.getSelectedRow();
                int studentId = (int) studentTableModel.getValueAt(selectedRow, 0); // ID kolonu

                try {
                    List<Student> all = studentDAO.getAllStudents();
                    for (Student s : all) {
                        if (s.getId() == studentId) {
                          
                            User u = userDAO.getUserById(s.getUserId());
                            if (u != null) {
                                txtUsername.setText(u.getUsername());
                                txtPassword.setText(u.getPassword());
                            } else {
                                txtUsername.setText("");
                                txtPassword.setText("");
                            }

                            txtName.setText(s.getName());
                            txtStudentNumber.setText(s.getStudentNumber());
                            txtTcNo.setText(s.getTcNo());
                            txtBirthDate.setText(s.getBirthDate());
                            if (s.getGender() != null)
                                cmbGender.setSelectedItem(s.getGender());

                            txtSchoolName.setText(s.getSchoolName());
                            txtClassName.setText(s.getClassName());
                            if (s.getDepartment() != null)
                                cmbDept.setSelectedItem(s.getDepartment());

                            txtPhone.setText(s.getPhone());
                            txtEmail.setText(s.getEmail());
                            txtCity.setText(s.getCity());
                            txtDistrict.setText(s.getDistrict());
                            txtAddress.setText(s.getAddress());

                            txtFather.setText(s.getFatherName());
                            txtMother.setText(s.getMotherName());
                            txtParentPhone.setText(s.getParentPhone());

                            txtLang.setText(s.getForeignLanguages());
                            txtHobbies.setText(s.getHobbies());
                            txtClubs.setText(s.getClubs());
                            txtCerts.setText(s.getCertificates());
                            txtBio.setText(s.getBio());

                            // Güncelleme moduna geçiş
                            btnAdd.setEnabled(false);
                            btnUpdate.setEnabled(true);
                            btnDelete.setEnabled(true);
                            break;
                        }
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });

        btnClear.addActionListener(e -> {
            studentTable.clearSelection();
            btnAdd.setEnabled(true);
            btnUpdate.setEnabled(false);
            btnDelete.setEnabled(false);

            txtUsername.setText("");
            txtPassword.setText("");
            txtName.setText("");
            txtStudentNumber.setText("");
            txtTcNo.setText("");
            txtBirthDate.setText("GG/AA/YYYY");
            txtPhone.setText("");
            txtEmail.setText("");
            txtCity.setText("");
            txtDistrict.setText("");
            txtAddress.setText("");
            txtFather.setText("");
            txtMother.setText("");
            txtParentPhone.setText("");
            txtLang.setText("");
            txtHobbies.setText("");
            txtClubs.setText("");
            txtCerts.setText("");
            txtBio.setText("");
            cmbGender.setSelectedIndex(0);
            cmbDept.setSelectedIndex(0);
            txtSchoolName.setText("Atatürk Anadolu Lisesi");
        });

        btnDelete.addActionListener(e -> {
            int selectedRow = studentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Lütfen silinecek öğrenciyi tablodan seçin.");
                return;
            }
            int id = (int) studentTableModel.getValueAt(selectedRow, 0);

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Bu öğrenciyi ve tüm verilerini silmek istediğinize emin misiniz?", "Silme Onayı",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    int userIdToDelete = -1;
                    List<Student> allStudents = studentDAO.getAllStudents();
                    for (Student s : allStudents) {
                        if (s.getId() == id) {
                            userIdToDelete = s.getUserId();
                            break;
                        }
                    }

                    if (userIdToDelete != -1) {
                        studentDAO.deleteStudent(id);
                        userDAO.deleteUser(userIdToDelete);
                        JOptionPane.showMessageDialog(this, "Öğrenci başarıyla silindi.");
                        loadStudents();
                        btnClear.doClick();
                    } else {
                        JOptionPane.showMessageDialog(this, "Silinecek öğrencinin kullanıcı bilgisi bulunamadı.");
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Silme Hatası: " + ex.getMessage());
                }
            }
        });

        btnUpdate.addActionListener(e -> {
            int selectedRow = studentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Lütfen güncellenecek öğrenciyi tablodan seçin.");
                return;
            }

            // Validasyon: TC No 11 hane mi?
            String tc = txtTcNo.getText().trim();
            if (!tc.isEmpty() && tc.length() != 11) {
                JOptionPane.showMessageDialog(this, "HATA: TC Kimlik No 11 haneli olmalıdır!", "Validasyon Hatası",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            int id = (int) studentTableModel.getValueAt(selectedRow, 0);

            try {
                int userId = 0;
                List<Student> all = studentDAO.getAllStudents();
                for (Student s : all) {
                    if (s.getId() == id) {
                        userId = s.getUserId();
                        break;
                    }
                }

                Student s = new Student(
                        id, userId,
                        txtName.getText(), txtStudentNumber.getText(),
                        tc, txtBirthDate.getText(), "", (String) cmbGender.getSelectedItem(), "",
                        txtAddress.getText(), txtPhone.getText(), txtEmail.getText(), txtCity.getText(),
                        txtDistrict.getText(),
                        txtFather.getText(), txtMother.getText(), txtParentPhone.getText(),
                        txtSchoolName.getText(), txtClassName.getText(), (String) cmbDept.getSelectedItem(),
                        txtLang.getText(), txtHobbies.getText(), txtClubs.getText(), txtCerts.getText(),
                        txtBio.getText());

                studentDAO.updateStudent(s);
                JOptionPane.showMessageDialog(this, "Bilgiler başarıyla GÜNCELLENDİ."); 
                loadStudents();
                btnClear.doClick(); 

            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Güncelleme Hatası: " + ex.getMessage());
            }
        });

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (txtUsername.getText().isEmpty() || new String(txtPassword.getPassword()).isEmpty() ||
                        txtName.getText().isEmpty() || txtStudentNumber.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(AdminDashboard.this,
                            "HATA: Kullanıcı Adı, Şifre, İsim ve Okul No zorunludur!");
                    return;
                }

                // TC Validasyonu Eklemede de yapılmalı
                String tc = txtTcNo.getText().trim();
                if (!tc.isEmpty() && tc.length() != 11) {
                    JOptionPane.showMessageDialog(AdminDashboard.this, "HATA: TC Kimlik No 11 haneli olmalıdır!",
                            "Validasyon Hatası", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                try {
                    String username = txtUsername.getText();

                    if (userDAO.isUsernameExists(username)) {
                        JOptionPane.showMessageDialog(AdminDashboard.this,
                                "HATA: Bu kullanıcı adı ('" + username
                                        + "') zaten alınmış!\nLütfen farklı bir kullanıcı adı seçin.",
                                "Kayıt Hatası", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    String password = new String(txtPassword.getPassword());
                    User newUser = new User(0, username, password, "student");
                    userDAO.addUser(newUser);
                    User createdUser = userDAO.login(username, password);

                    if (createdUser != null) {
                        Student s = new Student(
                                0, createdUser.getId(),
                                txtName.getText(), txtStudentNumber.getText(),
                                tc, txtBirthDate.getText(), "", (String) cmbGender.getSelectedItem(), "",
                                txtAddress.getText(), txtPhone.getText(), txtEmail.getText(), txtCity.getText(),
                                txtDistrict.getText(),
                                txtFather.getText(), txtMother.getText(), txtParentPhone.getText(),
                                txtSchoolName.getText(), txtClassName.getText(), (String) cmbDept.getSelectedItem(),
                                txtLang.getText(), txtHobbies.getText(), txtClubs.getText(), txtCerts.getText(),
                                txtBio.getText());

                        studentDAO.addStudent(s);

                        JOptionPane.showMessageDialog(AdminDashboard.this, "Yeni öğrenci başarıyla KAYDEDİLDİ.");
                        loadStudents();
                        btnClear.doClick();
                    } else {
                        JOptionPane.showMessageDialog(AdminDashboard.this,
                                "Kullanıcı oluşturulamadı. Lütfen tekrar deneyin.");
                    }

                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(AdminDashboard.this, "Kayıt Hatası: " + ex.getMessage());
                }
            }
        });

        JButton logoutButton = new JButton("Çıkış Yap");
        logoutButton.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        bottomPanel.add(logoutButton);

        studentPanel.add(bottomPanel, BorderLayout.SOUTH);
    }

    private DefaultTableModel gradeTableModel;
    private JTable gradeTable;

    private void createGradePanel() {
        gradePanel = new JPanel(new BorderLayout(10, 10));
        gradePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Not Girişi"));

        studentComboBox = new JComboBox<>();
        JTextField lessonField = new JTextField();
        JTextField midtermField = new JTextField();
        JTextField finalField = new JTextField();
        JButton saveButton = new JButton("Not Kaydet");

        inputPanel.add(new JLabel("Öğrenci Seç:"));
        inputPanel.add(studentComboBox);
        inputPanel.add(new JLabel("Ders Adı:"));
        inputPanel.add(lessonField);
        inputPanel.add(new JLabel("Vize Notu:"));
        inputPanel.add(midtermField);
        inputPanel.add(new JLabel("Final Notu:"));
        inputPanel.add(finalField);
        inputPanel.add(new JLabel("")); 
        inputPanel.add(saveButton);

        gradePanel.add(inputPanel, BorderLayout.NORTH);

        gradeTableModel = new DefaultTableModel();
        gradeTableModel.setColumnIdentifiers(new Object[] { "Ders", "Vize", "Final", "Ortalama" });
        gradeTable = new JTable(gradeTableModel);
        JScrollPane scrollPane = new JScrollPane(gradeTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Öğrencinin Notları"));

        gradePanel.add(scrollPane, BorderLayout.CENTER);
        studentComboBox.addActionListener(e -> {
            StudentItem selected = (StudentItem) studentComboBox.getSelectedItem();
            if (selected != null) {
                loadGradesForStudent(selected.id);
            }
        });

        saveButton.addActionListener(e -> {
            StudentItem selected = (StudentItem) studentComboBox.getSelectedItem();
            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Lütfen bir öğrenci seçin.");
                return;
            }
            if (lessonField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ders adı boş bırakılamaz.");
                return;
            }
            if (midtermField.getText().trim().isEmpty() || finalField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vize ve Final notları boş bırakılamaz.");
                return;
            }

            try {
                int midterm = Integer.parseInt(midtermField.getText());
                int finalExam = Integer.parseInt(finalField.getText());
                String lesson = lessonField.getText();

                if (midterm < 0 || midterm > 100 || finalExam < 0 || finalExam > 100) {
                    JOptionPane.showMessageDialog(this, "Notlar 0 ile 100 arasında olmalıdır.");
                    return;
                }

                Grade grade = new Grade(0, selected.id, lesson, midterm, finalExam);

                if (gradeDAO.addOrUpdateGrade(grade)) {
                    JOptionPane.showMessageDialog(this, "Not başarıyla kaydedildi.");
                    lessonField.setText("");
                    midtermField.setText("");
                    finalField.setText("");

                    loadGradesForStudent(selected.id);
                } else {
                    JOptionPane.showMessageDialog(this, "Veritabanı hatası oluştu.");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Lütfen notları sayısal girin.");
            }
        });
    }
    private void loadGradesForStudent(int studentId) {
        gradeTableModel.setRowCount(0);
        List<Grade> grades = gradeDAO.getGradesByStudentId(studentId);

        if (grades.isEmpty()) {
            return;
        }

        for (Grade g : grades) {
            double average = (g.getMidterm() * 0.4) + (g.getFinalExam() * 0.6);
            gradeTableModel.addRow(new Object[] {
                    g.getLessonName(),
                    g.getMidterm(),
                    g.getFinalExam(),
                    String.format("%.2f", average)
            });
        }
    }

    private void loadStudents() {
        studentTableModel.setRowCount(0);
        studentComboBox.removeAllItems();

        try {
            List<Student> students = studentDAO.getAllStudents();
            for (Student s : students) {
                studentTableModel.addRow(new Object[] {
                        s.getId(),
                        s.getName(),
                        s.getStudentNumber(),
                        s.getClassName(),
                        s.getSchoolName(),
                        (s.getFatherName() != null ? s.getFatherName() : "-")
                });
                studentComboBox.addItem(new StudentItem(s.getId(), s.getName()));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Öğrenci listesi yüklenirken hata: " + e.getMessage());
        }
    }

    private static class StudentItem {
        int id;
        String name;

        public StudentItem(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return name + " (ID: " + id + ")";
        }
    }
}
