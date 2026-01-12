package com.example.CRUD.operation.Service;


import com.example.CRUD.operation.Entity.Book;
import com.example.CRUD.operation.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public Book save(Book book){
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public Book getById(Long id){
        return bookRepository.findById(id).orElse(null);
    }

//    public Book updateBook(Long id,Book book){
//        Book b = bookRepository.findById(id).orElseThrow(() -> new RuntimeException());
//        b.setBookName(book.getBookName());
//        b.setAmount(book.getAmount());
//        b.setTitle(book.getTitle());
//        return bookRepository.save(b);
//    }

    public String delete(Long id){
        bookRepository.deleteById(id);
        return "deleted successfully";
    }
}
