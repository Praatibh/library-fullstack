package com.library.management.service;

import com.library.management.model.Book;
import com.library.management.model.IssuedBook;
import com.library.management.model.Student;
import com.library.management.repository.BookRepository;
import com.library.management.repository.IssuedBookRepository;
import com.library.management.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class IssueServiceImpl implements IssueService {

    @Autowired
    private IssuedBookRepository issuedBookRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public IssuedBook issueBook(Long bookId, Long studentId) {
        Book book = bookRepository.findById(bookId.intValue()).orElse(null);
        Student student = studentRepository.findById(studentId.intValue()).orElse(null);

        if (book != null && student != null && book.getAvailable_copies() > 0) {
            book.setAvailable_copies(book.getAvailable_copies() - 1);
            bookRepository.save(book);

            IssuedBook issuedBook = new IssuedBook();
            issuedBook.setBook(book);
            issuedBook.setStudent(student);
            issuedBook.setIssue_date(Timestamp.from(Instant.now()));
            issuedBook.setDue_date(Timestamp.from(Instant.now().plus(14, ChronoUnit.DAYS)));

            return issuedBookRepository.save(issuedBook);
        }
        return null;
    }

    @Override
    public IssuedBook returnBook(Long issueId) {
        IssuedBook issuedBook = issuedBookRepository.findById(issueId.intValue()).orElse(null);
        if (issuedBook != null) {
            Book book = issuedBook.getBook();
            book.setAvailable_copies(book.getAvailable_copies() + 1);
            bookRepository.save(book);

            issuedBook.setReturn_date(Timestamp.from(Instant.now()));

            long daysOverdue = ChronoUnit.DAYS.between(issuedBook.getDue_date().toInstant(), issuedBook.getReturn_date().toInstant());
            if (daysOverdue > 0) {
                BigDecimal fine = new BigDecimal(daysOverdue * 5);
                issuedBook.setFine_amount(fine);
            }

            return issuedBookRepository.save(issuedBook);
        }
        return null;
    }

    @Override
    public List<IssuedBook> getAllIssuedBooks() {
        return issuedBookRepository.findAll();
    }

    @Override
    public List<IssuedBook> getIssuedBooksByStudent(Long studentId) {
        return issuedBookRepository.findByStudent_StudentId(studentId.intValue());
    }
}
