package ManajemenPerpustakaan2;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Library {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (findBookById(book.getId()) != null) {
            System.out.println("ID buku sudah ada. Gunakan ID lain.");
            return;
        }
        books.add(book);
        System.out.println("Buku ditambahkan: " + book.getTitle());
    }

    public boolean removeBook(String bookId) {
        Book b = findBookById(bookId);
        if (b == null) {
            System.out.println("Buku tidak ditemukan.");
            return false;
        }
        if (b.isBorrowed()) {
            System.out.println("Buku sedang dipinjam. Tidak bisa dihapus.");
            return false;
        }
        books.remove(b);
        System.out.println("Buku dihapus: " + b.getTitle());
        return true;
    }

    public Book findBookByTitle(String title) {
        String t = title.toLowerCase();
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(t)) return b;
        }
        return null;
    }

    public Book findBookById(String id) {
        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(id)) return b;
        }
        return null;
    }

    public List<Book> findBooksByCategory(Category category) {
        return books.stream().filter(b -> b.getCategory() == category).collect(Collectors.toList());
    }

    public List<Book> findBooksByStatus(boolean isBorrowed) {
        return books.stream().filter(b -> b.isBorrowed() == isBorrowed).collect(Collectors.toList());
    }

    public void showAvailableBooks() {
        System.out.println("--- Daftar Buku Tersedia ---");
        boolean any = false;
        for (Book b : books) {
            if (!b.isBorrowed()) {
                System.out.println(b);
                any = true;
            }
        }
        if (!any) System.out.println("Tidak ada buku tersedia saat ini.");
    }

    public void listAllBooks() {
        System.out.println("--- Semua Buku di Perpustakaan ---");
        if (books.isEmpty()) {
            System.out.println("Belum ada buku di perpustakaan.");
            return;
        }
        for (Book b : books) {
            System.out.println(b);
        }
    }
}