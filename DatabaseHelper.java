package com.school.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;


public class DatabaseHelper {
    private static final String DB_NAME = "SchoolDB"; 
    private static java.util.List<String> getPossibleServers() {
        java.util.List<String> servers = new java.util.ArrayList<>();
        
        servers.add(".");
        servers.add("(local)");
        servers.add("localhost");
        servers.add("127.0.0.1"); 

        servers.add("localhost\\SQLEXPRESS");
        servers.add(".\\SQLEXPRESS");
        servers.add("localhost\\MSSQLSERVER");

        try {
            String hostname = java.net.InetAddress.getLocalHost().getHostName();
            if (hostname != null && !hostname.isEmpty()) {
                servers.add(hostname);
                servers.add(hostname + "\\SQLEXPRESS");
            }
        } catch (Exception e) {
        }

        return servers;
    }

    private static String activeBaseUrl = null;

    public static void initializeDatabase() throws SQLException {
        SQLException lastError = null;
        boolean connected = false;

        java.util.List<String> servers = getPossibleServers();

        System.out.println("--------------------------------------------------");
        System.out.println("SQL Server Bağlantı Denemeleri Başlıyor...");
        System.out.println("NOT: Java uygulamaları SQL Server'a bağlanmak için");
        System.out.println("TCP/IP protokolünün ETKİN olmasını gerektirir.");
        System.out.println("--------------------------------------------------");

        // Olası sunucuları sırayla dene
        for (String server : servers) {
            System.out.print("Sunucu: " + server + " deneniyor... ");

            String tryUrl = "jdbc:sqlserver://" + server
                    + ";databaseName=master;integratedSecurity=true;encrypt=false;trustServerCertificate=true;loginTimeout=3;";

            try (Connection conn = DriverManager.getConnection(tryUrl);
                    Statement stmt = conn.createStatement()) {

                System.out.println(" [BAŞARILI]");
                activeBaseUrl = "jdbc:sqlserver://" + server
                        + ";integratedSecurity=true;encrypt=false;trustServerCertificate=true;";
                connected = true;

                String sql = "IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = '" + DB_NAME + "') " +
                        "BEGIN " +
                        "CREATE DATABASE " + DB_NAME + " " +
                        "END";
                stmt.executeUpdate(sql);
                System.out.println(">> Veritabanı 'SchoolDB' hazir.");

                break;

            } catch (SQLException e) {
                lastError = e;
                System.out.println(" [BAŞARISIZ]");
                
            }
        }

        if (!connected) {
            System.err.println("\n!!! AŞAĞIDAKİ ADIMLARI KONTROL EDİN !!!");
            System.err.println("1. SQL Server Configuration Manager'ı açın.");
            System.err.println("2. 'SQL Server Network Configuration' -> 'Protocols for...' kısmına gelin.");
            System.err.println("3. 'TCP/IP' seçeneğine sağ tıklayıp 'Enable' (Etkinleştir) yapın.");
            System.err.println("4. SQL Server servisini yeniden başlatın.");
            System.err.println("--------------------------------------------------");

            if (lastError != null)
                throw lastError;
            throw new SQLException("Hiçbir sunucuya bağlanılamadı. TCP/IP ayarlarını kontrol edin.");
        }

        createTables();
    }

    
    private static void createTables() throws SQLException {
        String dbUrl = activeBaseUrl + ";databaseName=" + DB_NAME;

        try (Connection conn = DriverManager.getConnection(dbUrl);
                Statement stmt = conn.createStatement()) {

          
            String userTable = "IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='Users' AND xtype='U') " +
                    "CREATE TABLE Users (" +
                    "id INT PRIMARY KEY IDENTITY(1,1), " +
                    "username NVARCHAR(50) UNIQUE NOT NULL, " +
                    "password NVARCHAR(50) NOT NULL, " +
                    "role NVARCHAR(20) NOT NULL)";
            stmt.executeUpdate(userTable);

            String adminCheck = "IF NOT EXISTS (SELECT * FROM Users WHERE username='admin') " +
                    "INSERT INTO Users (username, password, role) VALUES ('admin', 'admin', 'admin')";
            stmt.executeUpdate(adminCheck);

            String studentTable = "IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='Students' AND xtype='U') " +
                    "CREATE TABLE Students (" +
                    "id INT PRIMARY KEY IDENTITY(1,1), " +
                    "user_id INT UNIQUE FOREIGN KEY REFERENCES Users(id), " +
                    "name NVARCHAR(100) NOT NULL, " +
                    "student_number NVARCHAR(20) UNIQUE NOT NULL, " +
                    "school_name NVARCHAR(100) DEFAULT 'Atatürk Anadolu Lisesi', " +
                    "class_name NVARCHAR(20), " +
                    "tc_no NVARCHAR(11), " +
                    "birth_date NVARCHAR(20), " +
                    "birth_place NVARCHAR(50), " +
                    "gender NVARCHAR(10), " +
                    "blood_group NVARCHAR(5), " +
                    "address NVARCHAR(255), " +
                    "phone NVARCHAR(20), " +
                    "email NVARCHAR(100), " +
                    "city NVARCHAR(50), " +
                    "district NVARCHAR(50), " +
                    "father_name NVARCHAR(100), " +
                    "mother_name NVARCHAR(100), " +
                    "parent_phone NVARCHAR(20), " +
                    "department NVARCHAR(50), " +
                    "foreign_languages NVARCHAR(255), " +
                    "hobbies NVARCHAR(500), " +
                    "clubs NVARCHAR(255), " +
                    "certificates NVARCHAR(500), " +
                    "bio NVARCHAR(1000)" +
                    ")";
            stmt.executeUpdate(studentTable);

            addSocketIfMissing(stmt, "school_name", "NVARCHAR(100) DEFAULT 'Atatürk Anadolu Lisesi'");
            addSocketIfMissing(stmt, "class_name", "NVARCHAR(20)");
            addSocketIfMissing(stmt, "tc_no", "NVARCHAR(11)");
            addSocketIfMissing(stmt, "birth_date", "NVARCHAR(20)");
            addSocketIfMissing(stmt, "birth_place", "NVARCHAR(50)");
            addSocketIfMissing(stmt, "gender", "NVARCHAR(10)");
            addSocketIfMissing(stmt, "blood_group", "NVARCHAR(5)");
            addSocketIfMissing(stmt, "address", "NVARCHAR(255)");
            addSocketIfMissing(stmt, "phone", "NVARCHAR(20)");
            addSocketIfMissing(stmt, "email", "NVARCHAR(100)");
            addSocketIfMissing(stmt, "city", "NVARCHAR(50)");
            addSocketIfMissing(stmt, "district", "NVARCHAR(50)");
            addSocketIfMissing(stmt, "father_name", "NVARCHAR(100)");
            addSocketIfMissing(stmt, "mother_name", "NVARCHAR(100)");
            addSocketIfMissing(stmt, "parent_phone", "NVARCHAR(20)");
            addSocketIfMissing(stmt, "department", "NVARCHAR(50)");
            addSocketIfMissing(stmt, "foreign_languages", "NVARCHAR(255)");
            addSocketIfMissing(stmt, "hobbies", "NVARCHAR(500)");
            addSocketIfMissing(stmt, "clubs", "NVARCHAR(255)");
            addSocketIfMissing(stmt, "certificates", "NVARCHAR(500)");
            addSocketIfMissing(stmt, "bio", "NVARCHAR(1000)");

            String gradeTable = "IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='Grades' AND xtype='U') " +
                    "CREATE TABLE Grades (" +
                    "id INT PRIMARY KEY IDENTITY(1,1), " +
                    "student_id INT FOREIGN KEY REFERENCES Students(id), " +
                    "lesson_name NVARCHAR(50) NOT NULL, " +
                    "midterm INT, " +
                    "final_exam INT)";
            stmt.executeUpdate(gradeTable);

            System.out.println("Tablolar kontrol edildi/oluşturuldu.");

        } catch (SQLException e) {
            throw e;
        }
    }

    
    private static void addSocketIfMissing(Statement stmt, String colName, String type) {
        
        try {
            stmt.executeUpdate("ALTER TABLE Students ADD " + colName + " " + type);
        } catch (SQLException e) {
           
        }
    }

  
    public static Connection getConnection() throws SQLException {
        if (activeBaseUrl == null) {
            throw new SQLException("Veritabanı başlatılmadı (activeBaseUrl null).");
        }
        return DriverManager.getConnection(activeBaseUrl + ";databaseName=" + DB_NAME);
    }
}
