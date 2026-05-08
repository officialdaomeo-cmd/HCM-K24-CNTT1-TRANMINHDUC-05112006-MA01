package com.example.hackathon0508.controller;

import com.example.hackathon0508.model.Book;
import com.example.hackathon0508.service.BookSerivce;
import jakarta.servlet.ServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookSerivce bookSerivce;

    @GetMapping
    public String bookShowList(Model model){
        model.addAttribute("books", bookSerivce.getAllBooks());
        return "book-list";
    }

    @GetMapping("/create")
    public String openFormAddBook(Model model){
        model.addAttribute("bookss",new Book());
        return "book-form";
    }
    @PostMapping("/create")
    public String createBook(@Valid @ModelAttribute("bookss") Book book, BindingResult result) {
        if (result.hasErrors()) {
            return "book-form";
        }
        bookSerivce.addBook(book);
        return "redirect:/books";
    }
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable("id") Long id ){
        bookSerivce.deleteBook(id);
        return "redirect:/books";
    }


    @GetMapping("/updateForm/{id}")
    public String openFormUpdateBook( @PathVariable("id") Long id ,  Model model){
        Book book = bookSerivce.getBookById(id);
        if(book==null) return "book-list";
        model.addAttribute("bookss",book);
        return "book-form-update";
    }
    @PostMapping("/saveUpdate")
    public String saveUpdate( @Valid @ModelAttribute("bookss") Book book , BindingResult result ){
        if(result.hasErrors()) return "redirect:/book-form-update";
        bookSerivce.updateBook(book);
        return "redirect:/books";
    }
    @GetMapping("/search")
    public String searchKey(@RequestParam("keyword") String keyword , Model model){
        List<Book> books= bookSerivce.searchKey(keyword);
        model.addAttribute("books",books);
        model.addAttribute("keyword",keyword);
        return "book-list";
    }

}
