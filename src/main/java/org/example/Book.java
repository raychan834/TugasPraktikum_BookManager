package org.example;

import java.util.Objects;

public final class Book {
    private final String title;
    private final String author;
    private final int year;

    public Book(String title, String author, int year) {
        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("Judul buku tidak boleh kosong");
        }
        if (author == null || author.isEmpty()) {
            throw new IllegalArgumentException("Penulis tidak boleh kosong");
        }
        if (year <= 0) {
            throw new IllegalArgumentException("Tahun terbit tidak valid");
        }
        this.title = title;
        this.author = author;
        this.year = year;
    }

    // Getter
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }

    @Override
    public String toString() {
        return String.format("Book[title=%s, author=%s, year=%d]", title, author, year);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return year == book.year &&
                Objects.equals(title, book.title) &&
                Objects.equals(author, book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, year);
    }
}
