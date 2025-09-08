package com.example.BookManagementSystem.service;

import com.example.BookManagementSystem.model.Book;
import com.example.BookManagementSystem.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository repo;


    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    public Book getById(int id) {
        return repo.findById(id).orElse(null);
    }


    public void addBooks(Book book) {
        repo.save(book);
    }


    public void updateBooks(Book book) {
        repo.save(book);
    }


    public void deleteBook(int id) {
        repo.deleteById(id);
    }
}
