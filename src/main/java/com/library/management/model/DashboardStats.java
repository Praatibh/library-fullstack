package com.library.management.model;

public class DashboardStats {
    private long totalBooks;
    private long totalStudents;
    private long issuedBooks;
    private long defaultersCount;

    public DashboardStats(long totalBooks, long totalStudents, long issuedBooks, long defaultersCount) {
        this.totalBooks = totalBooks;
        this.totalStudents = totalStudents;
        this.issuedBooks = issuedBooks;
        this.defaultersCount = defaultersCount;
    }

    public long getTotalBooks() {
        return totalBooks;
    }

    public void setTotalBooks(long totalBooks) {
        this.totalBooks = totalBooks;
    }

    public long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public long getIssuedBooks() {
        return issuedBooks;
    }

    public void setIssuedBooks(long issuedBooks) {
        this.issuedBooks = issuedBooks;
    }

    public long getDefaultersCount() {
        return defaultersCount;
    }

    public void setDefaultersCount(long defaultersCount) {
        this.defaultersCount = defaultersCount;
    }
}
