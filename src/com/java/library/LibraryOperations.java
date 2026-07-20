package com.java.library;
public interface LibraryOperations {
    void addBook(Book book);
    void issueBook(int id);
    void returnBook(int id);
    void searchBook(String name);
    void displayBooks();
}