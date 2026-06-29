package com.ved.SpringBoot.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ved.SpringBoot.model.Book;

public interface BookRepo extends JpaRepository<Book, Integer>{
}
