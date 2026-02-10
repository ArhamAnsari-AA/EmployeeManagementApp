package com.ems.service;

import com.ems.exception.DataFoundException;
import com.ems.exception.DataNotFoundException;
import com.ems.model.Employee;

import java.util.*;

public class EmployeeService implements Service{

    private Map<Integer, Employee> employeeDatabase;

    public EmployeeService(){
        employeeDatabase=new HashMap<>();
    }

    public void addEmployee(Employee employee)throws DataFoundException{
        if (employeeDatabase.containsKey(employee.getEmployeeId())){
            throw new DataFoundException("Employee Id " + employee.getEmployeeId() + "already exits! ");
        }
        employeeDatabase.put(employee.getEmployeeId(),employee);
    }


    public Map<Integer,Employee> getAllEmployees(){
        return employeeDatabase;

    }

    public Employee searchEmployeeById(int id)throws DataNotFoundException{
        Employee emp= employeeDatabase.get(id);
        if(emp==null){
            throw new DataNotFoundException("Employee Id " + id+ " not found ");
        }
        return emp;
    }

    public List<Employee> searchEmployeeByName(String name){
        List<Employee> result = new ArrayList<>();
        for(Employee emp : employeeDatabase.values()){
            if(emp.getName().toLowerCase().contains(name.toLowerCase())){
                result.add(emp);
            }
        }
        return result;
    }
 public List<Employee> searchEmployeeByDepartment(String department){
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employeeDatabase.values()){
           if (emp.getDepartment().equalsIgnoreCase(department)){
               result.add(emp);
            }
        }
        return result;
 }

    public void updateEmployee(int id, String name,String department ,double salary, String email){
        Employee emp = employeeDatabase.get(id);
        if(emp==null){
            throw new DataNotFoundException(" Employee id " + id+ " not found");
        }
        emp.setName(name);
        emp.setDepartment(department);
        emp.setSalary(salary);
        emp.setEmail(email);

    }

    public void deleteEmployee(int id){
        Employee emp = employeeDatabase.remove(id);
        if (emp==null){
            throw new DataFoundException(" Employee id " +id+ " not foud");
        }
    }

    public boolean isEmpty(){
        return employeeDatabase.isEmpty();
    }


}
