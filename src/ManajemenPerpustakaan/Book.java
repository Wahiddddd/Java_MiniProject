package ManajemenPerpustakaan;

class Book {
    private String title;
    private String author;
    private String terbit;
    private boolean isBorrowed;

    Book(String title, String author, String terbit){
        this.title = title;
        this.author = author;
        this.terbit = terbit;
        this.isBorrowed = false;
    }

    public String getTitle(){
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    //method pinjam buku
    public void borrowBook(){
        if(!isBorrowed){
            isBorrowed = true;
            System.out.println(title + " berhasil dipinjam.");
        } else{
            System.out.println("Buku sudah dipinjam.");
        }
    }

    //method kembalikan buku
    public void returnBook(){
        if(isBorrowed){
            isBorrowed = false;
            System.out.println(title + " buku berhasil dikembalikan");
        }else {
            System.out.println("Buku belum ada yang meminjam");
        }
    }

    @Override
    public String toString() {
        return title + " - " + author + " (" + terbit + ") " +
                (isBorrowed ? "[Dipinjam]" : "[Tersedia]");
    }
}
