package com.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.library.dto.BookDTO;
import com.library.entity.BookInformation;
import com.library.service.BookService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/book")
public class BookdetailsController {
	@Autowired
	BookService bookService;
	
	@RequestMapping("/bookregistration")
	public String bookregistration() {
		return "BookDetails";
	}
	
	@RequestMapping("/registration")
	public String insetBookDetails(BookDTO bookDTO, Model model) {
		if(bookService.addBookDetails(bookDTO)) {
			List<BookInformation> allBookDetails = bookService.getAllBookDetails();
		model.addAttribute("bookdetails", allBookDetails);
		return "DisplayAllBookDetails";
		}
		else {
			System.out.println( "Not Inserted");
			return null;
		}
		
	}
	
	@RequestMapping("/book/filterrequest")
	public String  filterrequest(String filterrequest, Model model) {
		
		List<BookInformation> list=bookService.findBookDetailsByUsingTittleOrAuthorOrLanguageOrCategory(filterrequest);
		model.addAttribute("allbookdetails", list);
		return "AllBookDetaailsOfCustomer";
	}
	

}
