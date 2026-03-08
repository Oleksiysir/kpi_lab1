package library.model;

import library.service.FileDataService;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();

    public void AddBook(Book book) {
        if (FindBookById(book.getId()) != null){
            throw new IllegalArgumentException("Книга з ID " + book.getId() + " вже існує.");
        }
        books.add(book);
    }
    public void RemoveBook (int id) {
        Book book = FindBookById(id);
        if (book == null){
            throw new NoSuchElementException("Книги з таким ID не існує.");
        }

        if (!book.isAvailable()) {
            for (Reader reader : readers){
                reader.getBorrowedBooks().removeIf(b -> b.getId() == id);
            }
        }
        books.remove(book);
    }

    public void AddReader(Reader reader) {
        if (FindReaderById(reader.getId()) != null){
            throw new IllegalArgumentException("Читач з ID " + reader.getId() + " вже існує.");
        }
        readers.add(reader);
    }
    public void RemoveReader(int id) {
        Reader reader = FindReaderById(id);
        if (reader == null){
            throw new NoSuchElementException("Читача з таким ID не існує.");
        }

        for (Book book : reader.getBorrowedBooks()){
            book.MarkAsReturned();
        }
        readers.remove(reader);
    }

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

    public void ImportBooks(FileDataService fileDataService, String fileName) throws IOException{
        List<Book> imported = fileDataService.LoadBooks(fileName);
        for (Book b : imported){
            if (FindBookById(b.getId())== null){
                AddBook(b);
            }
        }
    }
}

