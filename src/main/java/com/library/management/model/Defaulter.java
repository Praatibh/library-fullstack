package com.library.management.model;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "DEFAULTERS")
public class Defaulter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int defaulter_id;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    private BigDecimal dues_amount;
    private String status;

    // Getters and Setters

    public int getDefaulter_id() {
        return defaulter_id;
    }

    public void setDefaulter_id(int defaulter_id) {
        this.defaulter_id = defaulter_id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public BigDecimal getDues_amount() {
        return dues_amount;
    }

    public void setDues_amount(BigDecimal dues_amount) {
        this.dues_amount = dues_amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
