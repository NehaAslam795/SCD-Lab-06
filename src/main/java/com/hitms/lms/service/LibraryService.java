
package com.hitms.lms.service;

import java.util.ArrayList;
import java.util.List;

public class LibraryService {

    private List<String> availableBooks;
    private List<String> issuedBooks;

    public LibraryService() {
        availableBooks = new ArrayList<>();
        issuedBooks = new ArrayList<>();
    }

    // Adds a new book to the library.
    public void addBook(String title) {
        availableBooks.add(title);
        System.out.println("Book added: " + title);
    }

    // Issues the requested book only if it is available.
    // Moves the book from availableBooks to issuedBooks.
    public void issueBook(String title) {
        if (availableBooks.remove(title)) {
            issuedBooks.add(title);
            System.out.println("Book issued: " + title);
        } else {
            System.out.println("Book is not available: " + title);
        }
    }

    // Returns an issued book to the library.
    public void returnBook(String title) {
        if (issuedBooks.remove(title)) {
            availableBooks.add(title);
            System.out.println("Book returned: " + title);
        } else {
            System.out.println("Book was not issued: " + title);
        }
    }

    // Displays all available books.
    public void displayAvailableBooks() {
        System.out.println("Available Books: " + availableBooks);
    }

    /**
     * Finds a member by their ID.
     *
     * @param memberId the ID of the member to find
     * @param memberIds the list of existing member IDs
     * @return true if the member ID exists, otherwise false
     */
    public boolean findMemberById(String memberId, List<String> memberIds) {
        if (memberIds == null || memberId == null) {
            return false;
        }

        return memberIds.contains(memberId);
    }

    // Returns the total number of available books.
    public int getAvailableBookCount() {
        return availableBooks.size();
    }
}
