package com.learn.my_app;

public class Staff {
    private String staffName;
    private String staffTitle;
    private double staffSalary;
public Staff(){}
    public Staff( double staffSalary,String staffName , String staffTitle) {
        this.staffTitle = staffTitle;
        this.staffSalary = staffSalary;
        this.staffName = staffName;
    }
    public Staff(String shahad, String dr, int i){}

    public String getStaffTitle() {
        return staffTitle;
    }

    public void setStaffTitle(String staffTitle) {
        this.staffTitle = staffTitle;
    }

    public double getStaffSalary() {
        return staffSalary;
    }

    public void setStaffSalary(double staffSalary) {
        this.staffSalary = staffSalary;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }
}
