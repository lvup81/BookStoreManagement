package com.punith.BookStoreManagement.service;

import com.punith.BookStoreManagement.Repo.BookRepo;
import com.punith.BookStoreManagement.model.BookEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.util.List;

@Service
public class BookService {
    @Autowired
    BookRepo bookRepo;

    public BookEntity getBookById(int id) {
        return bookRepo.findById(id).get();

    }

    public void saveBook(BookEntity b) {
         bookRepo.save(b);
    }

    public List<BookEntity> getallBook() {
        return bookRepo.findAll();
    }

    public void deleteBookById(int id) {

        bookRepo.deleteById(id);
    }
}
