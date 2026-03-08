package library.model;

import library.service.CsvFileDataService;
import library.service.FileDataService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {
    private Library library;

    @BeforeEach
    void setUp(){
        library = new Library();
    }

    @Test
    void testAddBookSuccess() {
        Book book = new Book(1, "Кобраз", "Шевченко");
        library.AddBook(book);

        assertEquals(1, library.GetAllBooks().size(), "У бібліотеці має бути 1 книга");
        assertEquals(book, library.FindBookById(1), "Книги мають співпадати");
    }

    @Test
    void testAddDuplicateBookIdThrowsException() {
        library.AddBook(new Book(1, "Book1", "Author1"));
        Book duplicate = new Book(1, "Book2", "Author2");

        assertThrows(IllegalArgumentException.class, () -> {
            library.AddBook(duplicate);
        }, "Програма має забороняти однакові ID для книг");
    }

    @Test
    void testIssueBookChangesStatus() {
        Book book = new Book(10, "JavaBasics", "JohnDoe");
        Reader reader = new Reader(1, "Alex");

        library.AddBook(book);
        library.AddReader(reader);

        library.IssueBook(1, 10);

        assertFalse(book.isAvailable(), "Книга має бути позначена як видана");
        assertEquals(1, reader.getBorrowedBooks().size(), "У читача має бути 1 книга в списку");
    }

    @Test
    void testIssueNonExistentBookThrowsException() {
        library.AddReader(new Reader(1, "Alex"));

        assertThrows(NoSuchElementException.class, () -> {
            library.IssueBook(1, 999);
        });
    }

    @Test
    void testRemoveReaderReturnsBooksToStock() {
        Book book = new Book(1, "Title", "Author");
        Reader reader = new Reader(1, "Ivan");

        library.AddBook(book);
        library.AddReader(reader);
        library.IssueBook(1, 1);

        library.RemoveReader(1);

        assertTrue(book.isAvailable(), "Книга має знову стати вільною після видалення читача");
        assertNull(library.FindReaderById(1), "Читача не повинно бути в базі");
    }

    @Test
    void testRemoveBookFromLibraryAndReader() {
        Book book = new Book(1, "Clean Code", "Robert Martin");
        Reader reader = new Reader(1, "Developer");

        library.AddBook(book);
        library.AddReader(reader);
        library.IssueBook(1, 1);
        library.RemoveBook(1);

        assertTrue(reader.getBorrowedBooks().isEmpty(), "Список книг читача має стати порожнім");
        assertNull(library.FindBookById(1), "Книги не повинно бути в бібліотеці");
    }

    @Test
    void testAddDuplicateReaderIdThrowsException() {
        library.AddReader(new Reader(1, "Book1"));
        Reader duplicate = new Reader(1, "Book2");

        assertThrows(IllegalArgumentException.class, () -> {
            library.AddReader(duplicate);
        }, "Програма має забороняти однакові ID для читачів");
    }

    @Test
    void testAddReaderSuccess() {
        Reader reader = new Reader(1, "alex");
        library.AddReader(reader);

        assertEquals(1, library.GetAllReaders().size(), "У бібліотеці має бути 1 читач");
        assertEquals(reader, library.FindReaderById(1), "Читачі мають співпадати");
    }

    @Test
    void testIssueMultipleBooksToSingleReader() {
        Reader reader = new Reader(1, "Марія");
        Book book1 = new Book(101, "Clean Architecture", "Robert Martin");
        Book book2 = new Book(102, "Refactoring", "Martin Fowler");

        library.AddReader(reader);
        library.AddBook(book1);
        library.AddBook(book2);

        library.IssueBook(1, 101);
        library.IssueBook(1, 102);

        assertEquals(2, reader.getBorrowedBooks().size(), "Читач повинен мати можливість взяти кілька книг одночасно");
        assertTrue(reader.getBorrowedBooks().contains(book1));
        assertTrue(reader.getBorrowedBooks().contains(book2));
    }
}
