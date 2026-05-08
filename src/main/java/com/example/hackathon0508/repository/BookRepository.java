package com.example.hackathon0508.repository;

import com.example.hackathon0508.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

import static java.util.stream.Collectors.toList;

@Repository
public class BookRepository {

    private static List<Book> bookLists = new ArrayList<>();
    private static Long nextId = 4L;

    static {
        bookLists.add(new Book(001L, "Dac Nhan Tam", "Dung", 10, "Bia tap tri"));
        bookLists.add(new Book(002L, "Truyen Kieu", "Du", 9, "Bia tap tri 1"));
        bookLists.add(new Book(003L, "Lieu Trai Tri Di", "Hoang", 8, "Bia tap tri 2"));


    }

    public List<Book> getBookLists() {
        return bookLists;
    }

    public void addBook(Book book) {
        book.setId(nextId++);
        bookLists.add(book);
    }

    public boolean deleteBook(Long id) {
        return bookLists.removeIf(b -> b.getId().equals(id));
    }

    public Book getBookById(Long id) {
        return bookLists.stream()
                .filter(b -> b.getId().equals(id)).findFirst().orElse(null);
    }
public boolean updateBook(Book book){
        Book check = getBookById(book.getId());
        if(check!= null){
            check.setAuthor(book.getAuthor());
            check.setTitle(book.getTitle());
            check.setQuantity(book.getQuantity());
            check.setCoverImage(book.getCoverImage());
            return true;
        }
        return false;
}

public List<Book> searchKeyword(String keyWord){
        if(keyWord.isEmpty()){
            return bookLists;
        }
        return bookLists.stream()
                .filter(b->b.getTitle().toLowerCase().contains(keyWord.toLowerCase()) ||  b.getAuthor().toLowerCase().contains(keyWord.toLowerCase())).toList();
}

}