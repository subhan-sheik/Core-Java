package com.librarymanagement;


public class LibraryServiceImpl implements LibraryService {

    Book[] books = new Book[10];
    int count = 0;

    @Override
    public void createBook(Book book) {

        if (book == null) {
            System.out.println("Invalid book details!");
            return;
        }

        if (count >= books.length) {
            System.out.println("Library is full!");
            return;
        }

        for (int i = 0; i < count; i++) {
            if (books[i].getBookId() == book.getBookId()) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        books[count] = book;
        count++;

        System.out.println("Book added successfully!");
    }

    @Override
    public void updateBook(int bookId, String bookName,
                           String author, double price, int year) {

        for (int i = 0; i < count; i++) {

            if (bookId == books[i].getBookId()) {

                Book book = books[i];

                book.setBookName(bookName);
                book.setAuthor(author);
                book.setPrice(price);
                book.setYear(year);

                System.out.println("Book updated successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }

    @Override
    public void deleteBook(int bookId) {

        for (int i = 0; i < count; i++) {

            if (bookId == books[i].getBookId()) {

                for (int j = i; j < count - 1; j++) {
                    books[j] = books[j + 1];
                }

                books[count - 1] = null;
                count--;

                System.out.println("Book deleted successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }

    @Override
    public void findBookById(int bookId) {

        for (int i = 0; i < count; i++) {

            if (bookId == books[i].getBookId()) {
                books[i].displayBook();
                return;
            }
        }

        System.out.println("Book not found!");
    }

    @Override
    public void findAllBooks() {

        if (count == 0) {
            System.out.println("No books available!");
            return;
        }

        for (int i = 0; i < count; i++) {
            books[i].displayBook();
        }
    }

    @Override
    public void issueBook(int bookId) {

        for (int i = 0; i < count; i++) {

            if (books[i].getBookId() == bookId) {

                if (!books[i].isAvailable()) {
                    System.out.println("Book is already issued!");
                    return;
                }

                books[i].setAvailable(false);

                System.out.println("Book issued successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }

    @Override
    public void returnBook(int bookId) {

        for (int i = 0; i < count; i++) {

            if (books[i].getBookId() == bookId) {

                if (books[i].isAvailable()) {
                    System.out.println("Book is already available!");
                    return;
                }

                books[i].setAvailable(true);

                System.out.println("Book returned successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }
}
