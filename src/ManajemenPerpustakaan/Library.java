/*
Library
daftar buku (List)
daftar member (List)
 */

package ManajemenPerpustakaan;

import java.util.ArrayList;
import java.util.List;

class Library {
    private List<Book> books;
    private List<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public void borrowBook(String title, String memberId) {
        Book foundBook = null;
        Member foundMember = null;

        // Cari buku
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                foundBook = b;
                break;
            }
        }

        // Cari member
        for (Member m : members) {
            if (m.getMemberId().equalsIgnoreCase(memberId)) {
                foundMember = m;
                break;
            }
        }

        if (foundBook == null) {
            System.out.println("Buku tidak ditemukan!");
        } else if (foundBook.isBorrowed()) {
            System.out.println("Buku sudah dipinjam orang lain!");
        } else if (foundMember == null) {
            System.out.println("Member tidak ditemukan!");
        } else {
            foundBook.borrowBook();
            foundMember.borrowBook(foundBook);
            System.out.println(foundMember.getName() + " berhasil meminjam buku: " + foundBook.getTitle());
        }
    }

    public void returnBook(String title, String memberId) {
        Member foundMember = null;
        Book returnBook = null;

        // Cari member
        for (Member m : members) {
            if (m.getMemberId().equalsIgnoreCase(memberId)) {
                foundMember = m;
                break;
            }
        }

        if (foundMember == null) {
            System.out.println("Member tidak ditemukan!");
            return;
        }

        // Cari buku dalam daftar member
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title) && b.isBorrowed()) {
                returnBook = b;
                break;
            }
        }

        if (returnBook == null) {
            System.out.println("Buku tidak ditemukan dalam daftar pinjaman member!");
        } else {
            returnBook.returnBook();
            foundMember.returnBook(returnBook);
            System.out.println(foundMember.getName() + " berhasil mengembalikan buku: " + returnBook.getTitle());
        }
    }

    public void showAllBooks() {
        System.out.println("\n=== Semua Buku ===");
        for (Book b : books) System.out.println(b);
    }

    public void showAvailableBooks() {
        System.out.println("\n=== Buku Tersedia ===");
        for (Book b : books) if (!b.isBorrowed()) System.out.println(b);
    }

    public void showBorrowedBooks() {
        System.out.println("\n=== Buku Dipinjam ===");
        for (Book b : books) if (b.isBorrowed()) System.out.println(b);
    }

    public void showAllMembers() {
        System.out.println("\n=== Daftar Member ===");
        for (Member m : members) {
            System.out.println(m.getName() + " [" + m.getMemberId() + "]");
            m.showBorrowedBooks();
        }
    }
}
