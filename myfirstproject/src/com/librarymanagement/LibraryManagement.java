package com.librarymanagement;


import java.util.Scanner;

public class LibraryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibraryService service = new LibraryServiceImpl();

        while (true) {

            System.out.println("\n");
            System.out.println("╔══════════════════════════════════════════════╗");
            System.out.println("║                                              ║");
            System.out.println("║          📚 LIBRARY MANAGEMENT SYSTEM        ║");
            System.out.println("║                                              ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            System.out.println("║                                              ║");
            System.out.println("║     1.  ➤  Add Book                          ║");
            System.out.println("║     2.  ➤  Update Book                       ║");
            System.out.println("║     3.  ➤  Delete Book                       ║");
            System.out.println("║     4.  ➤  Search Book By ID                 ║");
            System.out.println("║     5.  ➤  Display All Books                 ║");
            System.out.println("║     6.  ➤  Issue Book                        ║");
            System.out.println("║     7.  ➤  Return Book                       ║");
            System.out.println("║     8.  ➤  Exit                              ║");
            System.out.println("║                                              ║");
            System.out.println("╚══════════════════════════════════════════════╝");

            System.out.print("\n  Enter your choice ➤ ");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:
                System.out.println("\n========== ADD NEW BOOK ==========");

                System.out.print("Enter Book ID          : ");
                int bookId = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Book Name        : ");
                String bookName = sc.nextLine();

                System.out.print("Enter Author Name      : ");
                String author = sc.nextLine();

                System.out.print("Enter Book Price       : ");
                double price = sc.nextDouble();

                System.out.print("Enter Publication Year : ");
                int year = sc.nextInt();

                Book book = new Book(
                    bookId, bookName, author, price, year, true
                );

                service.createBook(book);
                break;

            case 2:
                System.out.println("\n========== UPDATE BOOK ==========");

                System.out.print("Enter Book ID to update: ");
                int updateId = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Book Name    : ");
                String newName = sc.nextLine();

                System.out.print("Enter New Author       : ");
                String newAuthor = sc.nextLine();

                System.out.print("Enter New Price        : ");
                double newPrice = sc.nextDouble();

                System.out.print("Enter New Publication Year: ");
                int newYear = sc.nextInt();

                service.updateBook(
                    updateId, newName, newAuthor, newPrice, newYear
                );
                break;

            case 3:
                System.out.println("\n========== DELETE BOOK ==========");

                System.out.print("Enter Book ID to delete: ");
                int deleteId = sc.nextInt();

                service.deleteBook(deleteId);
                break;

            case 4:
                System.out.println("\n========== SEARCH BOOK ==========");

                System.out.print("Enter Book ID to search: ");
                int searchId = sc.nextInt();

                service.findBookById(searchId);
                break;

            case 5:
                System.out.println("\n========== ALL BOOKS ==========");

                service.findAllBooks();
                break;

            case 6:
                System.out.println("\n========== ISSUE BOOK ==========");

                System.out.print("Enter Book ID to issue: ");
                int issueId = sc.nextInt();

                service.issueBook(issueId);
                break;

            case 7:
                System.out.println("\n========== RETURN BOOK ==========");

                System.out.print("Enter Book ID to return: ");
                int returnId = sc.nextInt();

                service.returnBook(returnId);
                break;

            case 8:
                System.out.println("\n");
                System.out.println("╔══════════════════════════════════════════════╗");
                System.out.println("║                                              ║");
                System.out.println("║       Thank You for Visiting Our Library!    ║");
                System.out.println("║                                              ║");
                System.out.println("║              Happy Reading! 📚               ║");
                System.out.println("║                                              ║");
                System.out.println("╚══════════════════════════════════════════════╝");

                sc.close();
                return;

            default:
                System.out.println("\n  ⚠ Invalid choice! Please try again.");
            }
        }
    }
}


