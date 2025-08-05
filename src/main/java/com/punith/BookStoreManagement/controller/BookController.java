package com.punith.BookStoreManagement.controller;

import com.punith.BookStoreManagement.model.BookEntity;
import com.punith.BookStoreManagement.model.MyBook;
import com.punith.BookStoreManagement.service.BookService;
import com.punith.BookStoreManagement.service.MyBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.awt.print.Book;
import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private MyBookService myBookService;

    @GetMapping("/")
    public String Home(){
        return "home";
    }

    @GetMapping("/available_books")
    public ModelAndView availableBooks(){
        List<BookEntity> list = bookService.getallBook();
        return new ModelAndView("available_books","book",list);
    }

    @GetMapping("/my_books")
    public String myBooks(Model model){
        List<MyBook> list = myBookService.getallBooks();
        model.addAttribute("book",list);
        return "my_books";
    }

    @GetMapping("/book_register")
    public String bookRegister(){
        return "book_register";
    }

    @PostMapping("/save")
    public String addBook(@ModelAttribute BookEntity b){
        bookService.saveBook(b);
        return "redirect:/available_books";
    }

    @RequestMapping("/mylist/{id}")
    public String getMyList(@PathVariable("id") int id){
        BookEntity k = bookService.getBookById(id);
        MyBook b = new MyBook(k.getId(),k.getName(),k.getAuthor(),k.getPrice());
        myBookService.saveBook(b);
        return "redirect:/my_books";
    }

    @RequestMapping("/editBook/{id}")
    public String editBook(@PathVariable("id") int id,Model model){
        BookEntity j =bookService.getBookById(id);
        model.addAttribute("book",j);
       return "editBook";
    }

    @RequestMapping("/deletebook/{id}")
    public String deleteBook(@PathVariable("id") int id){
        bookService.deleteBookById(id);
        return  "redirect:/available_books";
    }
}
