package com.library.management.service;

import com.library.management.model.Book;

import java.util.List;

public interface BookService {
    Book addBook(Book book);
    Book updateBook(Long bookId, Book book);
    void deleteBook(Long bookId);
    List<Book> getAllBooks();
    List<Book> getAvailableBooks();
}
