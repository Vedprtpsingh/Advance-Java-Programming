package com.ved.SpringBoot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ved.SpringBoot.model.Book;
import com.ved.SpringBoot.repo.BookRepo;


@Service 
public class BookService {
	BookRepo bookrepo;

	public BookService(BookRepo bookrepo) {
		this.bookrepo = bookrepo;
	}

	public void saveBook(Book book) {
		bookrepo.save(book);
		
	}
	public Book getBookById(int id) {
	    return bookrepo.findById(id).orElse(null); 
	}
	public List<Book> getAllBooks() {
		return bookrepo.findAll();
	}
}
