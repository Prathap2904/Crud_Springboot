package com.example.CRUD.operation.Controller;

import com.example.CRUD.operation.Entity.Book;
import com.example.CRUD.operation.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping("save")
    public Book create(@RequestBody Book book){
        return bookService.save(book);
    }

    @GetMapping("all")
    public List<Book> getAll(){
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getById(@PathVariable Long id){
        return bookService.getById(id);
    }

//    @PutMapping("/{id}")
//    public Book updateBooks(@PathVariable Long id,@RequestBody Book book){
//        return bookService.updateBook(id,book);
//    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        return bookService.delete(id);
    }
}
