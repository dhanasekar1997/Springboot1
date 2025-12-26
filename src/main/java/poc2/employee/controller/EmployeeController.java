package poc2.employee.controller;

import org.springframework.web.bind.annotation.*;
import poc2.employee.dto.EmployeeDto;
import poc2.employee.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private EmployeeService employeeService;
    //Add employee
    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployeeDtoResponseEntity(@RequestBody EmployeeDto employeeDto)
    {
        EmployeeDto savedEmployee=employeeService.createEmployee(employeeDto);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }
    //Get Employee by id
    @GetMapping("{id}")
    public  ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("id") Long employeeId){
        EmployeeDto employeeDto=employeeService.getEmployeeById(employeeId);
        return new ResponseEntity<>(employeeDto,HttpStatus.OK);
    }
    //GEt ALL EMployess

    @GetMapping
    public  ResponseEntity<List<EmployeeDto>>  getAllEmployees()
    {
        List<EmployeeDto> employees=employeeService.getAllEmployees();
        return  new ResponseEntity<>(employees,HttpStatus.OK);
    }
    //Update Employee
    @PutMapping("{id}")
    public  ResponseEntity<EmployeeDto> updateEmployee(@PathVariable("id")Long employeeId,@RequestBody EmployeeDto updatedEmployee)
    {
        EmployeeDto employeeDto=employeeService.updateEmployee(employeeId,updatedEmployee);
        return  new ResponseEntity<>(employeeDto,HttpStatus.OK);

    }
    //Delete Employee
    @DeleteMapping("{id}")
    public  ResponseEntity<String> deleteEmployee(@PathVariable("id") Long employeeId)
    {
        employeeService.deleteEmployee(employeeId);
        return  ResponseEntity.ok("Deleted Successfully");
    }

}