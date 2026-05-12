package com.autoservice.model;

public class Owner {
    private int id;
    private String lastName;
    private String firstName;
    private String middleName;
    private String phone;

    public Owner() {//JSP, сервлеты, фреймворки создают объект и заполняют через set...()
    }

    public Owner(int id, String lastName, String firstName, String middleName, String phone) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getFullName() {
        return String.format("%s %s %s", escape(lastName), escape(firstName), escape(middleName));
    }

    private static String escape(String value) { //защита от XSS
        return value == null ? "" : value.replaceAll("<", "&lt;").replaceAll(">", "&gt;");
    }
}
