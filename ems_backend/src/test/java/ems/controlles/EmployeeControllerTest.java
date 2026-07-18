package ems.controlles;


import ems.entities.Employees;
import ems.services.EmployeeServiceImpl;
import ems.services.EmployeeServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@WebMvcTest(controllers = EmpoyesController.class)
public class EmployeeControllerTest {

   @Autowired
    MockMvc mockMvc;
   @MockitoBean
   EmployeeServices employeeServices;
@  Test
   public void createEmpTest() throws Exception{
      Employees emp=new Employees();
      employeeServices.create_Emp(emp);

   }

}
