package com.mycompany.pr4;

public class Customer {
    private int id;
    private String name;
    private String homeAddress;
    private String homePhone;
    private String businessAddress;
    private String businessPhone;
    private String fax;
    private String cellular;
    private String pager;
    private String maritalStatus;
    private int noOfChildren;
    private double annualIncome;
    private byte[] photograph;

    public Customer() {}

    public Customer(int id, String name, String homeAddress, String homePhone, 
                   String businessAddress, String businessPhone, String fax, 
                   String cellular, String pager, String maritalStatus, 
                   int noOfChildren, double annualIncome, byte[] photograph) {
        this.id = id;
        this.name = name;
        this.homeAddress = homeAddress;
        this.homePhone = homePhone;
        this.businessAddress = businessAddress;
        this.businessPhone = businessPhone;
        this.fax = fax;
        this.cellular = cellular;
        this.pager = pager;
        this.maritalStatus = maritalStatus;
        this.noOfChildren = noOfChildren;
        this.annualIncome = annualIncome;
        this.photograph = photograph;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getHomeAddress() { return homeAddress; }
    public void setHomeAddress(String homeAddress) { this.homeAddress = homeAddress; }
    
    public String getHomePhone() { return homePhone; }
    public void setHomePhone(String homePhone) { this.homePhone = homePhone; }
    
    public String getBusinessAddress() { return businessAddress; }
    public void setBusinessAddress(String businessAddress) { this.businessAddress = businessAddress; }
    
    public String getBusinessPhone() { return businessPhone; }
    public void setBusinessPhone(String businessPhone) { this.businessPhone = businessPhone; }
    
    public String getFax() { return fax; }
    public void setFax(String fax) { this.fax = fax; }
    
    public String getCellular() { return cellular; }
    public void setCellular(String cellular) { this.cellular = cellular; }
    
    public String getPager() { return pager; }
    public void setPager(String pager) { this.pager = pager; }
    
    public String getMaritalStatus() { return maritalStatus; }
    public void setMaritalStatus(String maritalStatus) { this.maritalStatus = maritalStatus; }
    
    public int getNoOfChildren() { return noOfChildren; }
    public void setNoOfChildren(int noOfChildren) { this.noOfChildren = noOfChildren; }
    
    public double getAnnualIncome() { return annualIncome; }
    public void setAnnualIncome(double annualIncome) { this.annualIncome = annualIncome; }
    
    public byte[] getPhotograph() { return photograph; }
    public void setPhotograph(byte[] photograph) { this.photograph = photograph; }
}
