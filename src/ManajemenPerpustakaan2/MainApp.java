package ManajemenPerpustakaan2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainApp {
    private static final String ADMIN_PASSWORD = "admin123"; // simple admin password
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Library library = new Library();

        // Sample data
        library.addBook(new Book("B001", "Introduction to Algorithms", "Cormen", Category.SCIENCE));
        library.addBook(new Book("B002", "Clean Code", "Robert C. Martin", Category.TECHNOLOGY));
        library.addBook(new Book("B003", "The Hobbit", "J.R.R. Tolkien", Category.FICTION));
        library.addBook(new Book("B004", "A Brief History of Time", "Stephen Hawking", Category.SCIENCE));
        library.addBook(new Book("B005", "Indonesia History", "Some Author", Category.HISTORY));

        List<User> users = new ArrayList<>();
        users.add(new Student("Ali", "S001", "Informatics"));
        users.add(new Student("Sinta", "S002", "Design"));
        users.add(new Staff("Budi", "T001", "Library"));
        users.add(new Staff("Dewi", "T002", "Admin"));

        User currentUser = null;

        System.out.println("=== WELCOME TO SIMPLE LIBRARY SYSTEM ===");

        // Simple login/choose user or create new
        currentUser = chooseOrCreateUser(users);

        int pilihan = 0;
        do {
            showMenu();
            pilihan = readInt("Pilih menu: ");
            switch (pilihan) {
                case 1:
                    library.listAllBooks();
                    break;
                case 2:
                    searchBookFlow(library);
                    break;
                case 3:
                    borrowFlow(library, currentUser);
                    break;
                case 4:
                    returnFlow(library, currentUser);
                    break;
                case 5:
                    adminAddBookFlow(library);
                    break;
                case 6:
                    System.out.println("Profil Anda: " + currentUser);
                    if (!currentUser.getBorrowedBooks().isEmpty()) {
                        System.out.println("Daftar pinjaman:");
                        currentUser.getBorrowedBooks().forEach(b -> System.out.println(" - " + b));
                    }
                    break;
                case 7:
                    System.out.println("Terima kasih! Sampai jumpa.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 7);

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n=== MENU ===");
        System.out.println("1. Lihat semua buku");
        System.out.println("2. Cari buku (judul)");
        System.out.println("3. Pinjam buku");
        System.out.println("4. Kembalikan buku");
        System.out.println("5. Tambah buku (Admin)");
        System.out.println("6. Lihat profil & pinjaman");
        System.out.println("7. Keluar");
    }

    private static User chooseOrCreateUser(List<User> users) {
        System.out.println("\nPilih user yang sudah ada atau buat user baru:");
        for (int i = 0; i < users.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, users.get(i));
        }
        System.out.printf("%d. Buat user baru\n", users.size() + 1);

        int choice = readInt("Pilihan: ");
        if (choice >= 1 && choice <= users.size()) {
            return users.get(choice - 1);
        } else {
            System.out.println("== Buat User Baru ==");
            System.out.println("1. Student");
            System.out.println("2. Staff");
            int t = readInt("Tipe user: ");
            scanner.nextLine();
            System.out.print("Nama: ");
            String nama = scanner.nextLine().trim();
            System.out.print("User ID: ");
            String uid = scanner.nextLine().trim();
            if (t == 1) {
                System.out.print("Major: ");
                String major = scanner.nextLine().trim();
                Student s = new Student(nama, uid, major);
                users.add(s);
                return s;
            } else {
                System.out.print("Department: ");
                String dept = scanner.nextLine().trim();
                Staff st = new Staff(nama, uid, dept);
                users.add(st);
                return st;
            }
        }
    }

    private static void searchBookFlow(Library library) {
        scanner.nextLine();
        System.out.print("Masukkan kata kunci judul: ");
        String kw = scanner.nextLine().trim();
        Book b = library.findBookByTitle(kw);
        if (b != null) {
            System.out.println("Ditemukan: " + b);
        } else {
            System.out.println("Buku dengan kata kunci tersebut tidak ditemukan.");
        }
    }

    private static void borrowFlow(Library library, User user) {
        scanner.nextLine();
        System.out.print("Masukkan ID buku yang ingin dipinjam: ");
        String id = scanner.nextLine().trim();
        Book b = library.findBookById(id);
        user.borrowBook(b);
    }

    private static void returnFlow(Library library, User user) {
        scanner.nextLine();
        System.out.print("Masukkan ID buku yang akan dikembalikan: ");
        String id = scanner.nextLine().trim();
        Book b = library.findBookById(id);
        user.returnBook(b);
    }

    private static void adminAddBookFlow(Library library) {
        scanner.nextLine();
        System.out.print("Masukkan password admin: ");
        String pw = scanner.nextLine().trim();
        if (!ADMIN_PASSWORD.equals(pw)) {
            System.out.println("Password salah. Tidak punya akses admin.");
            return;
        }
        System.out.print("ID buku: ");
        String id = scanner.nextLine().trim();
        System.out.print("Judul: ");
        String title = scanner.nextLine().trim();
        System.out.print("Author: ");
        String author = scanner.nextLine().trim();

        System.out.println("Kategori: ");
        for (Category c : Category.values()) {
            System.out.println("- " + c);
        }
        System.out.print("Pilih kategori (ketik persis): ");
        String cat = scanner.nextLine().trim();
        Category category;
        try {
            category = Category.valueOf(cat.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Kategori tidak valid. Gunakan SCIENCE, FICTION, HISTORY, atau TECHNOLOGY.");
            return;
        }

        Book newBook = new Book(id, title, author, category);
        library.addBook(newBook);
    }

    private static int readInt(String prompt) {
        int val = -1;
        while (true) {
            System.out.print(prompt);
            try {
                val = Integer.parseInt(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka. Coba lagi.");
            }
        }
        return val;
    }
}
