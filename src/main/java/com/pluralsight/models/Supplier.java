package com.pluralsight.models;

public class Supplier {
    private int companyID;
    private String companyName;
    private String contactName;
    private String country;

    public Supplier(int companyID, String companyName, String contactName, String country) {
        this.companyID = companyID;
        this.companyName = companyName;
        this.contactName = contactName;
        this.country = country;
    }

    public int getCompanyID() {
        return companyID;
    }

    public Supplier setCompanyID(int companyID) {
        this.companyID = companyID;
        return this;
    }

    public String getCompanyName() {
        return companyName;
    }

    public Supplier setCompanyName(String companyName) {
        this.companyName = companyName;
        return this;
    }

    public String getContactName() {
        return contactName;
    }

    public Supplier setContactName(String contactName) {
        this.contactName = contactName;
        return this;
    }

    public String getCountry() {
        return country;
    }

    public Supplier setCountry(String country) {
        this.country = country;
        return this;
    }
}
