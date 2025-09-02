package com.example.spring_boot.controller;

import com.example.spring_boot.repository.BookRepository;
import org.springframework.web.bind.annotation.*;
import com.example.spring_boot.model.Book;

import javax.naming.Name;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

@RestController
public class BookController {
    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepo){
        bookRepository = bookRepo;
    }

    @GetMapping("/books/{name}")
    public Book getBook(@PathVariable String name) {
        return bookRepository.getBook(name);
    }

    @GetMapping("/books")
    public ArrayList<Book> getAllBooks() {
       return bookRepository.getBooksList();
    }

    @PostMapping("/books")
    public void postBook(@RequestBody String name,
                         @RequestBody String author,
                         @RequestBody Integer numPages,
                         @RequestBody String lang){
        UUID id = UUID.randomUUID();
        LocalDateTime now = LocalDateTime.now();
        Book newBook = new Book(id,name,author,numPages,lang,now,now);
        bookRepository.addBook(newBook);
    }

    @DeleteMapping("/books/{id}")
    public void deleteBook(@RequestBody UUID id){
        bookRepository.deleteBook(id);
    }

}



