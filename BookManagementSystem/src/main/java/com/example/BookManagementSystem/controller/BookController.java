package com.example.BookManagementSystem.controller;

import com.example.BookManagementSystem.model.Book;
import com.example.BookManagementSystem.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class BookController {

    @Autowired
    private BookService service;

    @GetMapping("books")
    public List<Book> getAllBooks(){
        return service.getAllBooks();
    }

    @GetMapping("books/{id}")
    public Book getById(@PathVariable int id){
        return service.getById(id);
    }

    @PostMapping("books/add")
    public void addBooks(@RequestBody Book book){
        service.addBooks(book);
    }

    @PutMapping("books/update/{id}")
    public void update(@PathVariable int id,@RequestBody Book book){
        book.setId(id);
        service.updateBooks(book);
    }

    @DeleteMapping("books/delete/{id}")
    public void deleteBook(@PathVariable int id){
        service.deleteBook(id);
    }



}
