package library.model;

import library.service.CsvFileDataService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();

    public void addBook(Book book) {
        if (findBookById(book.getId()) != null){
            throw new IllegalArgumentException("Книга з ID " + book.getId() + " вже існує.");
        }
        books.add(book);
    }
    public void removeBook (int id) {
        Book book = findBookById(id);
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

    public void addReader(Reader reader) {
        if (findReaderById(reader.getId()) != null){
            throw new IllegalArgumentException("Читач з ID " + reader.getId() + " вже існує.");
        }
        readers.add(reader);
    }
    public void removeReader(int id) {
        Reader reader = findReaderById(id);
        if (reader == null){
            throw new NoSuchElementException("Читача з таким ID не існує.");
        }

        for (Book book : reader.getBorrowedBooks()){
            book.markAsReturned();
        }
        readers.remove(reader);
    }

    public Book findBookById(int id){
        return books.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
    }

    public Reader findReaderById(int id){
        return readers.stream().filter(r -> r.getId() == id).findFirst().orElse(null);
    }

    public List<Book> getAllBooks() { return new ArrayList<>(books); }
    public List<Reader> getAllReaders() { return new ArrayList<>(readers); }

    public void issueBook(int readerId, int bookId){
        Book book = findBookById(bookId);
        Reader reader = findReaderById(readerId);

        if (book == null) throw new NoSuchElementException("Книгу не знайдено!");
        if (reader == null) throw new NoSuchElementException("Читача не знайдено!");

        book.markAsBorrowed();
        reader.addBorrowedBook(book);
    }

    public void returnBook (int readerId, int bookId){
        Book book = findBookById(bookId);
        Reader reader = findReaderById((readerId));

        if (book != null && reader != null){
            book.markAsReturned();
            reader.removeBorrowedBook(book);
        }
    }

    public void exportAndSortBooks(CsvFileDataService fileDataService, String fileName) throws IOException {
        List<Book> sortedBooks = books.stream().sorted(Comparator.comparing(Book::getTitle)).collect(Collectors.toList());
        fileDataService.saveBooks(books, fileName);
    }

    public void importBooks(CsvFileDataService fileDataService, String fileName) throws IOException{
        List<Book> imported = fileDataService.loadBooks(fileName);
        for (Book b : imported){
            if (findBookById(b.getId())== null){
                addBook(b);
            }
        }
    }
}

