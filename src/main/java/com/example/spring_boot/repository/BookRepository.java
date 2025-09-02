package com.example.spring_boot.repository;

import com.example.spring_boot.controller.BookController;
import com.example.spring_boot.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Repository
public class BookRepository {

    private ArrayList<Book> booksList = new ArrayList<Book>();
    public BookRepository(){};

    public void addBook(Book book){
        booksList.add(book);
    }
    public void deleteBook(UUID id){
        booksList.remove(booksList.stream().filter(book->book.bookId().equals(id)).toArray()[0]);
    }
    public void updateBook(UUID id){
    }
    public Book getBook(String name){
        return booksList.stream().filter(book->book.bookName().equals(name)).findFirst().orElse(null);
    }

    public ArrayList<Book> getBooksList() {
        return booksList;
    }


}
