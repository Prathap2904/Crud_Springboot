package com.example.CRUD.operation.Repository;

import com.example.CRUD.operation.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository  extends JpaRepository<Book,Long> {
}
