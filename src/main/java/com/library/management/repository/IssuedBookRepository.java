package com.library.management.repository;

import com.library.management.model.IssuedBook;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IssuedBookRepository extends JpaRepository<IssuedBook, Integer> {
    List<IssuedBook> findByStudent_StudentId(int studentId);
}
