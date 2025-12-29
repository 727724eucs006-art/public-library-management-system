package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.examly.springapp.model.Book;
import com.examly.springapp.repository.BookRepo;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {
    @Autowired
    private BookRepo bookRepo;

    public Book addBook(Book book) {
        return bookRepo.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepo.findById(id).orElse(null);
    }

    public Book updateBook(Long id, Book book) {
        book.setBookId(id);
        return bookRepo.save(book);
    }

    public List<Book> getBooksByCategoryName(String categoryName) {
        return bookRepo.findByBookCategoryCategoryName(categoryName);
    }

    public List<Book> getBooksByTitle(String title) {
        return bookRepo.findByTitle(title);
    }
}
