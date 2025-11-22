package _26472.q8;

import java.time.LocalDate;

public class Book extends Section {
    private String title;
    private String author;
    private String ISBN;

    public Book(int id, LocalDate createdDate, LocalDate updatedDate,
                String libraryName, String location, String phoneNumber,
                String sectionName, String sectionCode,
                String title, String author, String ISBN)
            throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber, sectionName, sectionCode);
        if (title == null || title.trim().isEmpty()) throw new LibraryDataException("Title required");
        if (author == null || author.trim().isEmpty()) throw new LibraryDataException("Author required");
        if (ISBN == null || ISBN.length() < 10) throw new LibraryDataException("ISBN must be ≥ 10 chars");
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getISBN() { return ISBN; }
}
