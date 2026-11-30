package com.librarymanagement;

import java.lang.reflect.Member;

public interface LibraryService {
    void createBook(Book book);

    void updateBook(int bookId, String bookName,String author, double price, int year);

    void deleteBook(int bookId);

    void findBookById(int bookId);

    void findAllBooks();

    void issueBook(int bookId);

    void returnBook(int bookId);
}
