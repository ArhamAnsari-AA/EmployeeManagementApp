package com.ems.model;

import java.util.ArrayList;
import java.util.Iterator;

public class Employee {
    int employeeId;
    String name;
    String department;
    double salary;
    String email;

    public Employee(int employeeId,String name ,String department ,double salary,String email){
        this.employeeId=employeeId;
        this.name=name;
        this.department=department;
        this.salary=salary;
        this.email=email;

    }


    // Getters Method
    public int getEmployeeId(){
        return employeeId;
    }
    public String getName(){
        return name;
    }
    public String getDepartment(){
        return department;
    }
    public double getSalary(){
        return salary;
    }

    // Setters Method
    public String getEmail(){
        return email;
    }
    public void setEmployeeId(int employeeId){
        this.employeeId=employeeId;
    }
    public void setName(String  name){
        this.name=name;
    }

    public void setDepartment(String department){
        this.department=department;
    }
    public void setSalary(double salary){
        this.salary=salary;
    }
    public void setEmail(String email){
        this.email=email;
    }

    @Override
    public String toString(){
        return String.format( "| %-10d | %-20s | %-15s | %-10.2f | %-25s |",employeeId,name,department,salary,email);
    }

}
