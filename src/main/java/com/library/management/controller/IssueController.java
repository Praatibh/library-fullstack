package com.library.management.controller;

import com.library.management.model.IssuedBook;
import com.library.management.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issue")
public class IssueController {

    @Autowired
    private IssueService issueService;

    @PostMapping("/book")
    public IssuedBook issueBook(@RequestParam Long bookId, @RequestParam Long studentId) {
        return issueService.issueBook(bookId, studentId);
    }

    @PostMapping("/return/book")
    public IssuedBook returnBook(@RequestParam Long issueId) {
        return issueService.returnBook(issueId);
    }

    @GetMapping("/all")
    public List<IssuedBook> getAllIssuedBooks() {
        return issueService.getAllIssuedBooks();
    }

    @GetMapping("/student/{studentId}")
    public List<IssuedBook> getIssuedBooksByStudent(@PathVariable Long studentId) {
        return issueService.getIssuedBooksByStudent(studentId);
    }
}
