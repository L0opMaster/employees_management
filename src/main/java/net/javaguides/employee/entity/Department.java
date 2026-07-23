package net.javaguides.employee.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "departments")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private  String departmentName;

    @Column(nullable = false)
    private  String departmentDescription;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Employee> employees;

    public Department () {}
    public Department(Long id, String departmentName, String departmentDescription, List<Employee> employees) {
        this.id = id;
        this.departmentName = departmentName;
        this.departmentDescription = departmentDescription;
        this.employees = employees;
    }

    public String getDepartmentName () {
        return departmentName;
    }
    public void setDepartmentName (String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDepartmentDescription () {
        return departmentDescription;
    }
    public void setDepartmentDescription (String departmentDescription) {
        this.departmentDescription = departmentDescription;
    }

    public Long getId () {
        return id;
    }
    public void setId (Long id) {
        this.id = id;
    }

    public List<Employee> getEmployees() {
        return employees;
    }
    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}
