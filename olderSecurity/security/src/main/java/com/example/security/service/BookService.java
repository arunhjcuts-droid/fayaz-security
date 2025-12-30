package com.example.security.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.security.repository.BookRepository;
import com.example.security.entity.Book;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id){
        return bookRepository.findById(id);
    }

    public Book saveBook(Book book){
        return bookRepository.save(book);
    }

    public Optional<Book> updateBook(Long id,Book upbook){
        return bookRepository.findById(id).map(book->{
            upbook.setTitle(book.getTitle());
            upbook.setAuthor(book.getAuthor());
            return bookRepository.save(upbook);
        });
    }
    public boolean deleteBook(Long id){
        if(bookRepository.existsById(id)){
            bookRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
