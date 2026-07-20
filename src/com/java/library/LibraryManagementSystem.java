package com.java.library;
import java.util.Scanner;

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LibraryOperations library = new Librarian("Admin");

        while (true) {

            System.out.println("\nLIBRARY MANAGEMENT SYSTEM");

            System.out.println("1.Add Book");
            System.out.println("2.Issue Book");
            System.out.println("3.Return Book");
            System.out.println("4.Search Book");
            System.out.println("5.Display Available Books");
            System.out.println("6.Exit");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Book ID : ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Book Name : ");
                    String name = sc.nextLine();

                    System.out.print("Author : ");
                    String author = sc.nextLine();

                    Book book = new Book(id, name, author);

                    library.addBook(book);

                    break;

                case 2:

                    System.out.print("Enter Book ID : ");

                    library.issueBook(sc.nextInt());

                    break;

                case 3:

                    System.out.print("Enter Book ID : ");

                    library.returnBook(sc.nextInt());

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print("Enter Book Name : ");

                    library.searchBook(sc.nextLine());

                    break;

                case 5:

                    library.displayBooks();

                    break;

                case 6:

                    System.out.println("Thank You");

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }

        }

    }
}