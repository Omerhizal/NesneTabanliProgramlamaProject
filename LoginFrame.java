package com.school.gui;

import com.school.dao.UserDAO;
import com.school.dao.StudentDAO;
import com.school.model.User;
import com.school.model.Student;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;


public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private UserDAO userDAO;

    public LoginFrame() {
        userDAO = new UserDAO();
        setTitle("Öğrenci Not Sistemi - Giriş");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setLayout(new BorderLayout());
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Kullanıcı Adı:"));
        usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Şifre:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        JButton loginButton = new JButton("Giriş Yap");
        panel.add(new JLabel(""));
        panel.add(loginButton);

        add(panel, BorderLayout.CENTER);

        getRootPane().setDefaultButton(loginButton);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });
    }

    private void login() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        try {
            User user = userDAO.login(username, password);
            if (user != null) {
                JOptionPane.showMessageDialog(LoginFrame.this, "Giriş Başarılı: " + user.getRole());

                if ("admin".equalsIgnoreCase(user.getRole())) {
                    new AdminDashboard().setVisible(true);
                } else if ("student".equalsIgnoreCase(user.getRole())) {
                    StudentDAO sDao = new StudentDAO();
                    Student s = sDao.getStudentByUserId(user.getId());
                    if (s != null) {
                        new StudentDashboard(s).setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog(LoginFrame.this, "Öğrenci kaydı bulunamadı!", "Hata",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }
                dispose(); 
            } else {
                JOptionPane.showMessageDialog(LoginFrame.this, "Hatalı Kullanıcı Adı veya Şifre!");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(LoginFrame.this, "Veritabanı Hatası: " + ex.getMessage(), "Hata",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
