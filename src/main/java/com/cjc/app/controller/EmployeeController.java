package com.cjc.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.cjc.app.constant.EmployeeCredential;
import com.cjc.app.model.Employee;
import com.cjc.app.service.EmployeeService;

@Controller
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@RequestMapping(value = "/")
	public String handleLandingRequest()
	{
		return "index";
	}
	
	@RequestMapping(value = "/reg")
	public String handleRegRequest()
	{
		return "register";
	}
	
	@RequestMapping(value ="/register")
	public String handleRegisterRequest(@ModelAttribute Employee emp)
	{
		employeeService.saveEmployee(emp);
		return "index";
	}
	
	@RequestMapping(value = "/log")
	public String handleLogRequest()
	{
		return "login";
		
	}
	
	@RequestMapping(value = "/login")
	public String handleLoginRequest(@RequestParam String username , @RequestParam String password, Model model)
	{
		System.out.println("Username : " + username);
		System.out.println("Password : " + password);
		
		if(username.equalsIgnoreCase(EmployeeCredential.USERNAME)&& password.equals(EmployeeCredential.PASSWORD))
		{
			List<Employee> list = employeeService.getEmployees();
			model.addAttribute("data", list);
			return "success";
		}
		
		return "index";
	}
	
	@RequestMapping(value="/delete")
	public String handleDeleteRequest(@RequestParam int eid , ModelMap modelmap)
	{
		employeeService.deleteEmployee(eid);
		
		List<Employee> list = employeeService.getEmployees();
		modelmap.addAttribute("data", list);
		return "success";
	}
	
	@RequestMapping(value = "/edit")
	public ModelAndView handleEditRequest(@RequestParam int eid)
	{
		Employee employee = employeeService.getEmployee(eid);
		
		ModelAndView m = new ModelAndView();
		m.setViewName("update");
		m.addObject("emp", employee);
		return m ; 
	}
	
	@RequestMapping(value = "/update")
	public ModelAndView handleUpdateRequest(@ModelAttribute Employee employee)
	{
		employeeService.saveEmployee(employee);
		
		List<Employee> list = employeeService.getEmployees();
		
		ModelAndView mv = new ModelAndView("success", "data", list);
		return mv;
	}
}
