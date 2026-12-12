package com.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.library.dto.UserInformationDTO;
import com.library.service.BookService;
import com.library.service.UserService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	UserService userService;
	@Autowired
	BookService bookService;

	@RequestMapping("/userregistrationpage")
	public String userRegistrationPage( ) {
		return "UserRegistration";
	}
	
	@RequestMapping("/registration")
	public void UserRegistration( @Valid UserInformationDTO userInformationDTO) {
		
		if(userService.userRegistration(userInformationDTO)) 
		{
			System.out.println("Registration Successfully");
		}
		else {
			System.out.println("Server Error");
		}
//		System.out.println(userInformationDTO);
	}
	@RequestMapping("/customerloginpage")
	public String customerLoginPage() {
		return "CustomerLogin";
	}
	
	
	
	@RequestMapping("/login")
	public String customerLoginRequest(String emailid, String password) {
		
		if(userService.userLogin(emailid, password)) {
			return "DisplayAllBookDetails";
		}
		else {
			return "Invalid EmailId And Password";
		}
	}

}
