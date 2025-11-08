package com.library.management.service;

import com.library.management.model.IssuedBook;

import java.util.List;

public interface IssueService {
    IssuedBook issueBook(Long bookId, Long studentId);
    IssuedBook returnBook(Long issueId);
    List<IssuedBook> getAllIssuedBooks();
    List<IssuedBook> getIssuedBooksByStudent(Long studentId);
}
