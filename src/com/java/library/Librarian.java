package com.java.library;

import java.io.*;
import java.util.ArrayList;

public class Librarian extends Person implements LibraryOperations {

    ArrayList<Book> books = new ArrayList<>();

    String file = "books.txt";

    public Librarian(String name) {
        super(name);
        loadBooks();
    }

    @Override
    public void addBook(Book book) {

        // Check duplicate Book ID
        for (Book b : books) {
            if (b.getBookId() == book.getBookId()) {
                System.out.println("Book ID Already Exists.");
                return;
            }
        }

        books.add(book);

        saveBooks();

        System.out.println("Book Added Successfully.");
    }

    @Override
    public void issueBook(int id) {

        for (Book b : books) {

            if (b.getBookId() == id) {

                if (!b.isIssued()) {

                    b.setIssued(true);

                    saveBooks();

                    System.out.println("Book Issued Successfully.");

                } else {

                    System.out.println("Book Already Issued.");
                }

                return;
            }
        }

        System.out.println("Book Not Found.");
    }

    @Override
    public void returnBook(int id) {

        for (Book b : books) {

            if (b.getBookId() == id) {

                if (b.isIssued()) {

                    b.setIssued(false);

                    saveBooks();

                    System.out.println("Book Returned Successfully.");

                } else {

                    System.out.println("Book Already Available.");
                }

                return;
            }
        }

        System.out.println("Book Not Found.");
    }

    @Override
    public void searchBook(String name) {

        boolean found = false;

        for (Book b : books) {

            if (b.getBookName().equalsIgnoreCase(name)) {

                System.out.println("--------------------");
                System.out.println(b);

                found = true;
            }
        }

        if (!found) {

            System.out.println("Book Not Found.");
        }
    }

    @Override
    public void displayBooks() {

        boolean found = false;

        for (Book b : books) {

            if (!b.isIssued()) {

                System.out.println("--------------------");
                System.out.println(b);

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Available Books.");
        }
    }

    private void saveBooks() {

        try {

            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream(file));

            out.writeObject(books);

            out.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private void loadBooks() {

        File f = new File(file);

        if (!f.exists()) {
            return;
        }

        try {

            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(file));

            books = (ArrayList<Book>) in.readObject();

            in.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}