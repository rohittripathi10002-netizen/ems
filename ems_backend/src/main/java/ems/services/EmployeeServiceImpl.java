package ems.services;

import ems.entities.Employees;
import ems.exceptions.ResourceNotFoundException;
import ems.repository.EmployesRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class EmployeeServiceImpl implements EmployeeServices{
    @Autowired
    private EmployesRepo employesRepo;

    @Override
    public Employees create_Emp(Employees employees) {
        Employees saveEmp = employesRepo.save(employees);
        return saveEmp;
    }

    @Override
    public Employees getEmpById(Long employeeId) {
        Employees employees=employesRepo.findById(employeeId).orElseThrow(()->new ResourceNotFoundException("Employee Not Found given id"+employeeId));
        return employees;
    }

    @Override
    public List<Employees> getAllEmpoyess() {
        List<Employees> employees=employesRepo.findAll();
        return employees;
    }

    @Override
    public Employees updateEmp(Long employeeId, Employees updatedEmployess) {

        Employees employees=employesRepo.findById(employeeId).orElseThrow(()->new ResourceNotFoundException("Employee Not Found given id"+employeeId));


        employees.setFirstName(updatedEmployess.getFirstName());
        employees.setLastName(updatedEmployess.getLastName());
        employees.setEmailId(updatedEmployess.getEmailId());

        Employees updatedEmp=employesRepo.save(employees);
        return updatedEmp;
    }

    @Override
    public void deleteByID(Long empId) {
        employesRepo.deleteById(empId);
    }

}
