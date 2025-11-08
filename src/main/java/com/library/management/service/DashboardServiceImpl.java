package com.library.management.service;

import com.library.management.model.DashboardStats;
import com.library.management.repository.BookRepository;
import com.library.management.repository.DefaulterRepository;
import com.library.management.repository.IssuedBookRepository;
import com.library.management.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private IssuedBookRepository issuedBookRepository;

    @Autowired
    private DefaulterRepository defaulterRepository;

    @Override
    public DashboardStats getDashboardStats() {
        long totalBooks = bookRepository.count();
        long totalStudents = studentRepository.count();
        long issuedBooks = issuedBookRepository.count();
        long defaultersCount = defaulterRepository.count();
        return new DashboardStats(totalBooks, totalStudents, issuedBooks, defaultersCount);
    }
}
