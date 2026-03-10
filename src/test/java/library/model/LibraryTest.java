package library.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
        library.addBook(book);

        assertEquals(1, library.getAllBooks().size(), "У бібліотеці має бути 1 книга");
        assertEquals(book, library.findBookById(1), "Книги мають співпадати");
    }

    @Test
    void testAddDuplicateBookIdThrowsException() {
        library.addBook(new Book(1, "Book1", "Author1"));
        Book duplicate = new Book(1, "Book2", "Author2");

        assertThrows(IllegalArgumentException.class, () -> {
            library.addBook(duplicate);
        }, "Програма має забороняти однакові ID для книг");
    }

    @Test
    void testIssueBookChangesStatus() {
        Book book = new Book(10, "JavaBasics", "JohnDoe");
        Reader reader = new Reader(1, "Alex");

        library.addBook(book);
        library.addReader(reader);

        library.issueBook(1, 10);

        assertFalse(book.isAvailable(), "Книга має бути позначена як видана");
        assertEquals(1, reader.getBorrowedBooks().size(), "У читача має бути 1 книга в списку");
    }

    @Test
    void testIssueNonExistentBookThrowsException() {
        library.addReader(new Reader(1, "Alex"));

        assertThrows(NoSuchElementException.class, () -> {
            library.issueBook(1, 999);
        });
    }

    @Test
    void testRemoveReaderReturnsBooksToStock() {
        Book book = new Book(1, "Title", "Author");
        Reader reader = new Reader(1, "Ivan");

        library.addBook(book);
        library.addReader(reader);
        library.issueBook(1, 1);

        library.removeReader(1);

        assertTrue(book.isAvailable(), "Книга має знову стати вільною після видалення читача");
        assertNull(library.findReaderById(1), "Читача не повинно бути в базі");
    }

    @Test
    void testRemoveBookFromLibraryAndReader() {
        Book book = new Book(1, "Clean Code", "Robert Martin");
        Reader reader = new Reader(1, "Developer");

        library.addBook(book);
        library.addReader(reader);
        library.issueBook(1, 1);
        library.removeBook(1);

        assertTrue(reader.getBorrowedBooks().isEmpty(), "Список книг читача має стати порожнім");
        assertNull(library.findBookById(1), "Книги не повинно бути в бібліотеці");
    }

    @Test
    void testAddDuplicateReaderIdThrowsException() {
        library.addReader(new Reader(1, "Book1"));
        Reader duplicate = new Reader(1, "Book2");

        assertThrows(IllegalArgumentException.class, () -> {
            library.addReader(duplicate);
        }, "Програма має забороняти однакові ID для читачів");
    }

    @Test
    void testIssueMultipleBooksToSingleReader() {
        Reader reader = new Reader(1, "Марія");
        Book book1 = new Book(101, "Clean Architecture", "Robert Martin");
        Book book2 = new Book(102, "Refactoring", "Martin Fowler");

        library.addReader(reader);
        library.addBook(book1);
        library.addBook(book2);

        library.issueBook(1, 101);
        library.issueBook(1, 102);

        assertEquals(2, reader.getBorrowedBooks().size(), "Читач повинен мати можливість взяти кілька книг одночасно");
        assertTrue(reader.getBorrowedBooks().contains(book1));
        assertTrue(reader.getBorrowedBooks().contains(book2));
    }

    @Test
    void testAddReaderSuccess() {
        Reader reader = new Reader(1, "alex");
        library.addReader(reader);

        assertEquals(1, library.getAllReaders().size(), "У бібліотеці має бути 1 читач");
        assertEquals(reader, library.findReaderById(1), "Читачі мають співпадати");
    }

}
