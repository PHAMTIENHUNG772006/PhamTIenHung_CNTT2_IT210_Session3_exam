package com.re.session3.controller;

import com.re.session3.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")
public class EmployeeController {


    @GetMapping("/")
    public String index(Model model){

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(1,"Hưng","IT",500));
        employees.add(new Employee(2,"Quang","Marketing",50000));
        employees.add(new Employee(3,"Hoàn","IT",35000));
        employees.add(new Employee(4,"SƠn","Education",20000));
        employees.add(new Employee(5,"Lợi","IT",45000));


        model.addAttribute("employees",employees);
        return "index";
    }
}
