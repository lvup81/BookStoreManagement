package com.punith.BookStoreManagement.service;

import com.punith.BookStoreManagement.Repo.MyRepo;
import com.punith.BookStoreManagement.model.MyBook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MyBookService {

    @Autowired
    private MyRepo myRepo;
    public void saveBook(MyBook book){
        myRepo.save(book);
    }


    public List<MyBook> getallBooks(){
        return myRepo.findAll();
    }

    public void deleteById(int id) {
        myRepo.deleteById(id);
    }
}
