package com.ems.service;

import com.ems.exception.DataFoundException;
import com.ems.exception.DataNotFoundException;
import com.ems.model.Employee;

import java.util.List;
import java.util.Map;

interface Service {

    void addEmployee(Employee employee)throws DataFoundException;
    Map<Integer ,Employee> getAllEmployees()throws DataNotFoundException;
    //searching operation
   Employee searchEmployeeById(int id)throws DataNotFoundException;
   List<Employee> searchEmployeeByName(String name) throws DataNotFoundException;
   List<Employee> searchEmployeeByDepartment(String department)throws DataNotFoundException;
    void updateEmployee(int employeeId, String name, String department ,double salary, String email)throws DataNotFoundException;
    void deleteEmployee(int id)throws DataNotFoundException;
    boolean isEmpty();

}
