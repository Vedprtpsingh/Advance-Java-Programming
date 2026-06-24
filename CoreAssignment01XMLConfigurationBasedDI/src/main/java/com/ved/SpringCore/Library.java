package com.ved.SpringCore;

public class Library {
	private String libraryName;
	private String location;
	private Book book;
	public Library(String libraryName, String location, Book book) {
		this.libraryName = libraryName;
		this.location = location;
		this.book = book;
	}
	public Book getBook() {
		return book;
	}

	@Override
	public String toString() {
		return "Library [libraryName=" + libraryName + ", location=" + location + ", book=" + book + "]";
	}
}