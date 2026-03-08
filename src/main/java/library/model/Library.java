package library.model;

import library.service.FileDataService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();

    public void AddBook(Book book) { books.add(book); }
    public void RemoveBook (int id) { books.removeIf(b -> b.getId() == id); }

    public void AddReader(Reader reader) { readers.add(reader); }
    public void RemoveReader(int id) { readers.removeIf(r -> r.getId() == id); }

    public Book FindBookById(int id){
        return books.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
    }

    public Reader FindReaderById(int id){
        return readers.stream().filter(r -> r.getId() == id).findFirst().orElse(null);
    }

    public List<Book> GetAllBooks() { return new ArrayList<>(books); }
    public List<Reader> GetAllReaders() { return new ArrayList<>(readers); }

    public void IssueBook(int readerId, int bookId){
        Book book = FindBookById(bookId);
        Reader reader = FindReaderById(readerId);

        if (book == null) throw new NoSuchElementException("Книгу не знайдено!");
        if (reader == null) throw new NoSuchElementException("Читача не знайдено!");

        book.MarkAsBorrowed();
        reader.AddBorrowedBook(book);
    }

    public void ReturnBook (int readerId, int bookId){
        Book book = FindBookById(bookId);
        Reader reader = FindReaderById((readerId));

        if (book != null && reader != null){
            book.MarkAsReturned();
            reader.RemoveBorrowedBook(book);
        }
    }

    public void ExportAndSortBooks(FileDataService fileDataService, String fileName) throws IOException {
        List<Book> sortedBooks = books.stream().sorted(Comparator.comparing(Book::getTitle)).collect(Collectors.toList());
        fileDataService.SaveBooks(books, fileName);
    }
}

