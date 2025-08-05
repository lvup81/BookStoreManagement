package com.punith.BookStoreManagement.controller;

import com.punith.BookStoreManagement.service.MyBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MyBookController {

    @Autowired
    MyBookService myBookService;

    @RequestMapping("/deleteMyList/{id}")
    private String deleteMyList(@PathVariable("id") int id){
        myBookService.deleteById(id);
        return "redirect:/my_books";
    }
}
