package com.library.management.service;

import com.library.management.model.Book;
import com.library.management.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    @Override
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Book updateBook(Long bookId, Book book) {
        Book existingBook = bookRepository.findById(bookId.intValue()).orElse(null);
        if (existingBook != null) {
            existingBook.setName(book.getName());
            existingBook.setAuthor(book.getAuthor());
            existingBook.setQuantity(book.getQuantity());
            existingBook.setAvailable_copies(book.getAvailable_copies());
            existingBook.setCategory(book.getCategory());
            existingBook.setPublication_date(book.getPublication_date());
            return bookRepository.save(existingBook);
        }
        return null;
    }

    @Override
    public void deleteBook(Long bookId) {
        bookRepository.deleteById(bookId.intValue());
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public List<Book> getAvailableBooks() {
        return bookRepository.findAll().stream().filter(book -> book.getAvailable_copies() > 0).collect(Collectors.toList());
    }
}
