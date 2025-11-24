/*
Buat sistem perpustakaan dengan fitur berikut:

Class yang dibutuhkan:
Book
title, author, isBorrowed
method: pinjamBuku(), kembalikanBuku()

Member
name, memberId, daftar buku yang sedang dipinjam

Library
daftar buku (List)
daftar member (List)

Fitur yang harus ada:
✅ Peminjaman buku (tidak bisa dipinjam jika sudah dipinjam orang lain)
✅ Pengembalian buku
✅ Riwayat peminjaman tiap member
✅ Menampilkan daftar buku tersedia
✅ Menampilkan daftar buku yang sedang dipinjam
 */

package ManajemenPerpustakaan;

public class MainManajemenPerpustakaan {
    public static void main(String[] args) {

        Library library = new Library();

        // Tambah Buku
        library.addBook(new Book("Java OOP", "Budi", "2020"));
        library.addBook(new Book("Data Structure", "Agus", "2021"));
        library.addBook(new Book("Database", "Dina", "2019"));

        // Tambah Member
        library.addMember(new Member("Wahid", "LIB001"));
        library.addMember(new Member("Kevin", "LIB002"));

        library.showAllBooks();
        library.showAllMembers();

        System.out.println("\n=== PROSES PEMINJAMAN ===");
        library.borrowBook("Java OOP", "LIB001");
        library.borrowBook("Database", "LIB002");

        library.showAvailableBooks();
        library.showBorrowedBooks();

        System.out.println("\n=== PROSES PENGEMBALIAN ===");
        library.returnBook("Java OOP", "LIB001");

        library.showAvailableBooks();
        library.showBorrowedBooks();
    }
}
