package ems.services;

import ems.entities.Employees;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface EmployeeServices  {

     Employees create_Emp(Employees employees);
     Employees getEmpById(Long employeeId);

    List<Employees> getAllEmpoyess();

    Employees updateEmp(Long empId, Employees updatedEmployess);

    void deleteByID(Long empId);



}
