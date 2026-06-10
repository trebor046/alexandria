package main;

public class Book {

    private String title;
    private String author;
    private int releaseYear;
    private String synopsis;
    private int pageNumber;
    private int availableQuantity;

    public Book(
            String title,
            String author,
            int releaseYear,
            String synopsis,
            int pageNumber,
            int availableQuantity
    ) {

        this.title = title;
        this.author = author;
        this.releaseYear = releaseYear;
        this.synopsis = synopsis;
        this.pageNumber = pageNumber;
        this.availableQuantity = availableQuantity;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(int pageNumber) {
        this.pageNumber = pageNumber;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    @Override
    public String toString() {

        return "Título: " + title +
                "\nAutor: " + author +
                "\nAno: " + releaseYear +
                "\nPáginas: " + pageNumber +
                "\nDisponível: " + availableQuantity +
                "\nSinopse: " + synopsis;
    }
}