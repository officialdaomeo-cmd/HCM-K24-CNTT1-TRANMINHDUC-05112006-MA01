package com.example.hackathon0508.service;


import com.example.hackathon0508.model.Book;
import com.example.hackathon0508.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookSerivce {
    @Autowired
    private BookRepository repository;


    public List<Book> getAllBooks() {
        return repository.getBookLists();
    }

    public void addBook(Book book) {
        repository.addBook(book);
    }

    public boolean deleteBook(Long id) {
        return repository.deleteBook(id);
    }
    public Book getBookById(Long id){
        return repository.getBookById(id);
    }
    public boolean updateBook(Book book){
        return repository.updateBook(book);
    }
    public List<Book> searchKey(String keyword){
        return repository.searchKeyword(keyword);
    }



}