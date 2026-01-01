package com.school.model;

public class Student {
    private int id;
    private int userId;
    private String name;
    private String studentNumber;
   
    private String tcNo;
    private String birthDate;
    private String birthPlace;
    private String gender;
   
    private String bloodGroup;
    private String address;
    private String phone;
    private String email;
    private String city;
    private String district;

    private String fatherName;
    private String motherName;
    private String parentPhone;
    private String schoolName = "Atatürk Anadolu Lisesi";
    private String className;
    private String department;

    private String foreignLanguages;
    private String hobbies;
    private String clubs;
    private String certificates;
    private String bio;

    public Student() {
    }

    public Student(int id, int userId, String name, String studentNumber,
            String tcNo, String birthDate, String birthPlace, String gender, String bloodGroup,
            String address, String phone, String email, String city, String district,
            String fatherName, String motherName, String parentPhone,
            String schoolName, String className, String department,
            String foreignLanguages, String hobbies, String clubs, String certificates, String bio) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.studentNumber = studentNumber;
        this.tcNo = tcNo;
        this.birthDate = birthDate;
        this.birthPlace = birthPlace;
        this.gender = gender;
        this.bloodGroup = bloodGroup;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.city = city;
        this.district = district;
        this.fatherName = fatherName;
        this.motherName = motherName;
        this.parentPhone = parentPhone;
        this.schoolName = schoolName;
        this.className = className;
        this.department = department;
        this.foreignLanguages = foreignLanguages;
        this.hobbies = hobbies;
        this.clubs = clubs;
        this.certificates = certificates;
        this.bio = bio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public String getTcNo() {
        return tcNo;
    }

    public void setTcNo(String tcNo) {
        this.tcNo = tcNo;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getBirthPlace() {
        return birthPlace;
    }

    public void setBirthPlace(String birthPlace) {
        this.birthPlace = birthPlace;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getMotherName() {
        return motherName;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }

    public String getParentPhone() {
        return parentPhone;
    }

    public void setParentPhone(String parentPhone) {
        this.parentPhone = parentPhone;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getForeignLanguages() {
        return foreignLanguages;
    }

    public void setForeignLanguages(String foreignLanguages) {
        this.foreignLanguages = foreignLanguages;
    }

    public String getHobbies() {
        return hobbies;
    }

    public void setHobbies(String hobbies) {
        this.hobbies = hobbies;
    }

    public String getClubs() {
        return clubs;
    }

    public void setClubs(String clubs) {
        this.clubs = clubs;
    }

    public String getCertificates() {
        return certificates;
    }

    public void setCertificates(String certificates) {
        this.certificates = certificates;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }
}
