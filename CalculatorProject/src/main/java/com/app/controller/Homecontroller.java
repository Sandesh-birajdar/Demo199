package com.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.servlet.view.InternalResourceViewResolver;


@Controller
public class Homecontroller {
	
	
	@RequestMapping("/")
     public String toCalculator() {
    	 
    	 return "calculator";
    	 
     }
	
	//Addition Method
	
	@RequestMapping("sum")
	public String addition() {

		return "Addition";

	}
	
	@RequestMapping("add")
	public String printAddition(@RequestParam("num1") int num1,@RequestParam("num2") int num2, Model m) {
		int res= num1 + num2;
		System.out.println(num1);
		System.out.println(num2);
		System.out.println("The Sum of num1 and num2 is: "+ res);
		
		m.addAttribute("Result",res);
		
		return "success";
		
	}
	
	//Substraction Methods
	
	@RequestMapping("minus")
	public String substraction() {
		return "Substraction";
	}
	
	@RequestMapping("sub")
	public String PrintSubstraction(@RequestParam("num1") int num1,@RequestParam("num2") int num2,Model m) {
		int res = num1 - num2;
		System.out.println(num1);
		System.out.println(num2);
		System.out.println("The subtraction of numbers : "+res);
		
		m.addAttribute("Result",res);
		return "success";
		
	}
	
	//Multipication Methods
	
	@RequestMapping("multi")
	public String multipaction() {
		return "Multipication";
	}
	
    @RequestMapping("mul")
	public String PrintMultipication(@RequestParam("num1") int num1,@RequestParam("num2") int num2,Model m) {
		int res = num1 * num2;
		System.out.println(num1);
		System.out.println(num2);
		System.out.println("The Multipication of numbers : "+res);
		
		m.addAttribute("Result",res);
		
		return "success";
		
	}
    
    //Division Methods
    @RequestMapping("division")
	public String division() {
		return "Division";
	}
	
    @RequestMapping("div")
	public String PrintDivision(@RequestParam("num1") int num1,@RequestParam("num2") int num2,Model m) {
		int res = num1 / num2;
		System.out.println(num1);
		System.out.println(num2);
		System.out.println("The Multipication of numbers : "+res);
		
		m.addAttribute("Result",res);
		return "success";
		
	}
	
	

}
