package com.ved.SpringBoot.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // Added import
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ved.SpringBoot.model.Book;
import com.ved.SpringBoot.service.BookService;

@Controller
public class BookController {
	private final BookService bookservice;

	BookController(BookService bookservice) {
		this.bookservice = bookservice;
	}

	@PostMapping("/addBook")
	public String addBooks(@ModelAttribute Book book) {
		bookservice.saveBook(book);
		// Tip: Redirecting to viewBook after saving prevents form resubmission on page refresh
		return "redirect:/viewBook"; 
	}
	
	@GetMapping("/viewBook")
	public String viewBooks(Model model) { // Added Model parameter
		List<Book> books = bookservice.getAllBooks(); // Fetches all records
		model.addAttribute("books", books);          // Packs them for the HTML template
		return "viewBook";
	}
	
	@GetMapping("/searchBook")
	public String searchBooks(@RequestParam(value = "bookID", required = false) Integer bookID, Model model) {
	    // Check if the user has actually submitted a search query
	    if (bookID != null) {
	        Book foundBook = bookservice.getBookById(bookID);
	        model.addAttribute("searchedBook", foundBook);
	        model.addAttribute("searched", true); // Flag to let HTML know a search happened
	    }
	    return "searchBook";
	}
}