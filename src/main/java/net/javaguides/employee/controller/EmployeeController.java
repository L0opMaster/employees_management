package net.javaguides.employee.controller;

import net.javaguides.employee.dto.EmployeeDto;
import net.javaguides.employee.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/{departmentId}/employees")
    public ResponseEntity<EmployeeDto> addEmployee (@RequestBody EmployeeDto employeeDto, @PathVariable Long departmentId) {
        EmployeeDto savedEmployeeDto1 = employeeService.addEmployee(departmentId, employeeDto);
        return ResponseEntity.ok(savedEmployeeDto1);
    }

    @GetMapping("/{departmentId}/employees/{Id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long departmentId,@PathVariable("Id") Long employeeId) {
        EmployeeDto employeeDto = employeeService.getEmployee(departmentId, employeeId);

        return ResponseEntity.ok(employeeDto);
    }

    @GetMapping("/{departmentId}/employees")
    public ResponseEntity<List<EmployeeDto>> getAllEmployeeByDepartmentId (@PathVariable Long departmentId) {
        List<EmployeeDto> employeeDto = employeeService.getAllEmployeeByDepartmentId(departmentId);

        return ResponseEntity.ok(employeeDto);

    }

    @PutMapping("/{departmentId}/employees/{employeeId}")
    public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable Long departmentId,@PathVariable Long employeeId,@RequestBody EmployeeDto employeeDto) {
        EmployeeDto employeeDto1 = employeeService.update(departmentId, employeeId, employeeDto);
        return ResponseEntity.ok(employeeDto1);
    }

    @DeleteMapping("{departmentId}/employees/{employeeId}")
    public ResponseEntity<String> deletedEmployee(@PathVariable Long departmentId,@PathVariable Long employeeId) {
        employeeService.deleteEmployee(departmentId, employeeId);

        return ResponseEntity.ok("Employee deleted successfully");
    }
}
