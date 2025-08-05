package com.punith.BookStoreManagement.Repo;

import com.punith.BookStoreManagement.model.MyBook;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MyRepo extends JpaRepository<MyBook,Integer> {
}
