package com.pluralsight;

public class Employee {
    //Attributes
    String employeeID;
    String name;
    int hoursWorked;
    double payRate;
    //Constructor

    //Getters and Setters
    public String getEmployeeID() {
        return employeeID;}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    public double getPayRate() {
        return payRate;
    }

    public void setPayRate(double payRate) {
        this.payRate = payRate;
    }

    public Employee(String employeeID, String name, int hoursWorked, double payRate) {
        this.employeeID = employeeID;
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.payRate = payRate;

        }
    public double getGrossPay(){
        return this.hoursWorked * this.payRate;
    }


    }
