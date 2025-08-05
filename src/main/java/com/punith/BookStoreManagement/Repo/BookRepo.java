package com.punith.BookStoreManagement.Repo;

import com.punith.BookStoreManagement.model.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepo extends JpaRepository<BookEntity,Integer> {

}
