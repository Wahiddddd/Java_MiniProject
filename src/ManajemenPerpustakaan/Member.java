/*
Member
name, memberId, daftar buku yang sedang dipinjam
 */

package ManajemenPerpustakaan;

import java.util.ArrayList;
import java.util.List;

class Member {
    String name;
    String memberId;
    List<Book> borrowedBooks;

    public Member(String name, String memberId) {
        this.name = name;
        this.memberId = memberId;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getMemberId() {
        return memberId;
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    public void showBorrowedBooks() {
        System.out.println("\nDaftar buku yang dipinjam oleh " + name);
        if (borrowedBooks.isEmpty()) {
            System.out.println("Tidak ada buku yang sedang dipinjam.");
        } else {
            for (Book b : borrowedBooks) {
                System.out.println("- " + b.getTitle());
            }
        }
    }
}
