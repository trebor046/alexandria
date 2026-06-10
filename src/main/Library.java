package main;

import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;

    public Library() {

        books = new ArrayList<>();

    }

    public void addBook(Book book) {

        books.add(book);

    }

    public ArrayList<Book> getBooks() {

        return books;

    }

    public Book findBook(String title) {

        for(Book book : books) {

            if(book.getTitle().equalsIgnoreCase(title)) {

                return book;

            }

        }

        return null;
    }

    public boolean removeBook(String title) {

        Book book = findBook(title);

        if(book != null) {

            books.remove(book);
            return true;

        }

        return false;
    }

    public boolean updateBook(
            String oldTitle,
            String newTitle,
            String newAuthor,
            int newYear,
            String newSynopsis,
            int newPages,
            int newQuantity
    ) {

        Book book = findBook(oldTitle);

        if(book != null) {

            book.setTitle(newTitle);
            book.setAuthor(newAuthor);
            book.setReleaseYear(newYear);
            book.setSynopsis(newSynopsis);
            book.setPageNumber(newPages);
            book.setAvailableQuantity(newQuantity);

            return true;

        }

        return false;
    }

    public String getRecentBooks() {

        StringBuilder builder = new StringBuilder();

        int start =
                Math.max(0, books.size() - 5);

        for(int i = start; i < books.size(); i++) {

            builder.append(
                    books.get(i).getTitle()
            );

            builder.append("\n");

        }

        return builder.toString();
    }

    public String getAllBooksFormatted() {

        StringBuilder builder =
                new StringBuilder();

        for(Book book : books) {

            builder.append(book);

            builder.append(
                    "\n\n--------------------------------\n\n"
            );

        }

        return builder.toString();
    }
}
