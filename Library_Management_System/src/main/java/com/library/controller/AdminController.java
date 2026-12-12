//package com.library.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.RequestMapping;
//
//import com.library.entity.BookInformation;
//import com.library.service.AdminSrevice;
//import com.library.service.BookService;

//@Controller
//@RequestMapping("/admin")
//public class AdminController {
//	
//	@Autowired
//	AdminSrevice adminSrevice;
//	
//	@Autowired
//	BookService bookService;
//	
//	
//	@RequestMapping("/adminloginpage")
//	public String adminLoginPage() {
//		return "AdminLoginPage";
//	}
//	
//	@RequestMapping("/adminregistration")
//	public void adminRegistration(int id) {
//          boolean b =adminSrevice.findById(id);
//          
//		
//		
//		
//	}
//
//}
