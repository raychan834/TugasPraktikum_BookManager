package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BookManagerTest {
    private BookManager bookManager;

    @BeforeEach
    void setUp() {
        bookManager = new BookManager();
    }

    @Test
    void testMenambahkanBuku() {
        Book book = new Book("Test Book", "Test Author", 2023);
        bookManager.addBook(book);
        assertEquals(1, bookManager.getBookCount());
    }

    @Test
    void testMenghapusBukuYangAda() {
        Book book = new Book("To Remove", "Author", 2023);
        bookManager.addBook(book);

        boolean removed = bookManager.removeBook("To Remove");
        assertTrue(removed);
        assertEquals(0, bookManager.getBookCount());
    }

    @Test
    void testMenghapusBukuYangTidakAda() {
        boolean removed = bookManager.removeBook("Not Exist");
        assertFalse(removed);
        assertEquals(0, bookManager.getBookCount());
    }

    @Test
    void testMencariBukuBerdasarkanAuthor() {
        Book b1 = new Book("Book One", "Author A", 2021);
        Book b2 = new Book("Book Two", "Author B", 2022);
        bookManager.addBook(b1);
        bookManager.addBook(b2);

        List<Book> result = bookManager.findBooksByAuthor("Author A");
        assertTrue(result.contains(b1));
        assertFalse(result.contains(b2));
    }

    @Test
    void testMencariBukuBerdasarkanTahun() {
        Book b1 = new Book("Book One", "Author A", 2021);
        Book b2 = new Book("Book Two", "Author B", 2022);
        bookManager.addBook(b1);
        bookManager.addBook(b2);

        List<Book> result = bookManager.findBooksByYear(2021);
        assertEquals(1, result.size());
        assertEquals("Book One", result.get(0).getTitle());
    }

    @Test
    void testMendapatkanSemuaBuku() {
        Book b1 = new Book("Book One", "Author A", 2021);
        Book b2 = new Book("Book Two", "Author B", 2022);
        bookManager.addBook(b1);
        bookManager.addBook(b2);

        List<Book> allBooks = bookManager.getAllBooks();
        assertEquals(2, allBooks.size());
        assertTrue(allBooks.contains(b1));
        assertTrue(allBooks.contains(b2));
    }
}
