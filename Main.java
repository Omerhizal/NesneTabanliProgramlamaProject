package com.school;

import com.school.db.DatabaseHelper;
import com.school.gui.LoginFrame;
import javax.swing.SwingUtilities;


public class Main {
    public static void main(String[] args) {
        try {
            DatabaseHelper.initializeDatabase();
        } catch (Exception e) {
            e.printStackTrace();

            javax.swing.JOptionPane.showMessageDialog(null, 
                "Veritabanına bağlanılamadı!\n\nHata: " + e.getMessage() + "\n\n" +
                "Lütfen SQL Server'ın çalıştığından ve\n" +
                "'Integrated Security' ayarlarının doğru olduğundan emin olun.",
                "Veritabanı Hatası", 
                javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginFrame().setVisible(true);
            }
        });
    }
}
