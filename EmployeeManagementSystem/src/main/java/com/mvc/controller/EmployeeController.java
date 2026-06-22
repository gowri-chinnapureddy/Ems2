package com.mvc.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.mvc.model.Employee;
import com.mvc.service.EmployeeService;

import jakarta.servlet.http.HttpSession;
import jakarta.websocket.Session;

@Controller

public class EmployeeController {
 private EmployeeService service;

 public EmployeeController(EmployeeService service) {
	super();
	this.service = service;
 }
 
 @RequestMapping("/")
 public ModelAndView home() {
	 return new ModelAndView("index.jsp");
 }
 
 @RequestMapping("/save")
 public ModelAndView saveEmployee(@ModelAttribute Employee employee) {
	 Employee obj = service.saveEmployee(employee);
	 ModelAndView mv = new ModelAndView("register.jsp");
	 if(obj != null) {
		 mv.addObject("status","employee registered sucessfulyyy....");
		 
	 }else {
		 mv.addObject("status","employee not find details");
		 
	 }
	 return mv;
	 
 }
 @RequestMapping("/login")
	public ModelAndView verify(@RequestParam String email,@RequestParam String password,HttpSession session) {
		ModelAndView mv=null;
		if(email.equals("admin@codegnan.com") && password.equals("admin@49")) {
			mv=new ModelAndView("admin.jsp");
			session.setAttribute("email", email);
		}else {
			Employee obj=service.verify(email,password);
			if(obj.getId() !=0) {
				mv=new ModelAndView("employee.jsp");
				session.setAttribute("email", email);
			}else {
				mv = new ModelAndView("login.jsp");
				mv.addObject("status","Inavalid login credintials");
			}
		}
		return mv;
		
	}
 @RequestMapping("/findAll")
 public ModelAndView getAllEmployee() {
	 List<Employee> empList = service.getAllEmployee();
	 ModelAndView mv = new ModelAndView("viewemps.jsp");
	 mv.addObject("empList",empList);
	 return mv;
	 
 }
 @RequestMapping("/edituser")
 public ModelAndView edituser(@ModelAttribute Employee employee) {
	 Employee obj = service.searchUser(employee.getId());
	  employee .setPassword(obj.getPassword());
	  service.saveEmployee(employee);
	  ModelAndView mv = new ModelAndView("findAll");
	  return mv;
 }
}
 
 
 
 
 
 
 
 
 

