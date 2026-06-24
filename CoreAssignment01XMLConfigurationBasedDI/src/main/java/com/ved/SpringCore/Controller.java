package com.ved.SpringCore;

public class Controller {

    private Library library;

    public Controller(Library library) {
        this.library = library;
    }

    public void displayLibrary() {
        System.out.println(library);
    }

    public void displayBook() {
        System.out.println(library.getBook());
    }
}