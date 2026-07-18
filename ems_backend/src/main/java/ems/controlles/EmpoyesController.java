package ems.controlles;

import ems.EmsBackendApplication;
import ems.entities.Employees;
import ems.services.EmployeeServices;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@NoArgsConstructor
@RequestMapping("/api/ems")
public class EmpoyesController {

    @Autowired
    private EmployeeServices employeeServices;

    @PostMapping("/create_emp")
    public ResponseEntity<Employees> create_emp(@RequestBody Employees employees)
    {
        Employees saveEmp = employeeServices.create_Emp(employees);
        return new ResponseEntity<>(saveEmp, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    ResponseEntity<Employees> getEmpById(@PathVariable("id") Long empId){
        Employees empById = employeeServices.getEmpById(empId);
        return new ResponseEntity<>(empById,HttpStatus.OK);
    }
    @GetMapping("/all_emp")
    ResponseEntity<List<Employees>> getAllEmp(){
        List<Employees> employees= employeeServices.getAllEmpoyess();
        return new ResponseEntity<>(employees,HttpStatus.OK);
    }

    @PutMapping("{id}")
    ResponseEntity<Employees> updateEmployee(@PathVariable("id") Long empId,
                                             @RequestBody Employees updatedEmployess){
        Employees employees=employeeServices.updateEmp(empId,updatedEmployess);
        return new ResponseEntity<>(employees,HttpStatus.OK);
    }
    @DeleteMapping("{id}")
    public String deleteByid(@PathVariable("id") Long empId){
         employeeServices.deleteByID(empId);
        return "Employee Hash been deleted";
    }


}
