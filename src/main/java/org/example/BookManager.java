package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BookManager {
    private final List<Book> books;

    public BookManager() {
        this.books = new ArrayList<>();
    }

    // Menambah buku
    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Buku tidak boleh null");
        }
        books.add(book);
    }

    // Menghapus buku berdasarkan judul
    public boolean removeBook(String title) {
        return books.removeIf(b -> b.getTitle().equalsIgnoreCase(title));
    }

    // Mendapatkan semua buku
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    // Mendapatkan jumlah buku
    public int getBookCount() {
        return books.size();
    }

    // Cari buku berdasarkan penulis
    public List<Book> findBooksByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    // Cari buku berdasarkan tahun
    public List<Book> findBooksByYear(int year) {
        return books.stream()
                .filter(b -> b.getYear() == year)
                .collect(Collectors.toList());
    }

    // Cek apakah buku ada berdasarkan judul
    public boolean exists(String title) {
        return books.stream().anyMatch(b -> b.getTitle().equalsIgnoreCase(title));
    }

    // Hapus semua buku
    public void clear() {
        books.clear();
    }
}
