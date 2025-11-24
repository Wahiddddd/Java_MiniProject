package ManajemenPerpustakaan2;

import ManajemenPerpustakaan2.Book;

import java.util.ArrayList;
import java.util.List;

public abstract class User {
    protected String name;
    protected String userId;
    protected List<Book> borrowedBooks = new ArrayList<>();

    public User(String name, String userId) {
        this.name = name;
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public String getUserId() {
        return userId;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public abstract int getMaxBooksAllowed();

    public boolean borrowBook(Book book) {
        if (book == null) {
            System.out.println("Buku tidak ditemukan.");
            return false;
        }
        if (book.isBorrowed()) {
            System.out.println("Buku sedang dipinjam orang lain.");
            return false;
        }
        if (borrowedBooks.size() >= getMaxBooksAllowed()) {
            System.out.println("Anda sudah mencapai batas maksimal peminjaman (" + getMaxBooksAllowed() + ").");
            return false;
        }
        boolean ok = book.borrowBook();
        if (ok) {
            borrowedBooks.add(book);
            System.out.println("Berhasil meminjam: " + book.getTitle());
            return true;
        } else {
            System.out.println("Gagal meminjam buku.");
            return false;
        }
    }

    public boolean returnBook(Book book) {
        if (book == null) {
            System.out.println("Buku tidak ditemukan.");
            return false;
        }
        if (!borrowedBooks.contains(book)) {
            System.out.println("Buku ini tidak ada di daftar pinjaman Anda.");
            return false;
        }
        boolean ok = book.returnBook();
        if (ok) {
            borrowedBooks.remove(book);
            System.out.println("Berhasil mengembalikan: " + book.getTitle());
            return true;
        } else {
            System.out.println("Gagal mengembalikan buku.");
            return false;
        }
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - Pinjaman: %d/%d", name, userId, borrowedBooks.size(), getMaxBooksAllowed());
    }
}

