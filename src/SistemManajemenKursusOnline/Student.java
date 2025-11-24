package SistemManajemenKursusOnline;

public class Student {
    private String name;
    private String email;
    private boolean isActive;

    //constructor
    public Student(String name, String email) {
        this.name = name;
        this.email = email;
        this.isActive = false; // default saat daftar → belum aktif
    }

    //membuat method menyalakan akun
    public void activateAccount() {
        //mengecek kondisi jika akun tidak aktif/sudah aktif
        if (!isActive) {
            isActive = true;
            System.out.println("Akun " + name + " berhasil diaktifkan.");
        } else {
            System.out.println("Akun " + name + " sudah aktif.");
        }
    }

    //membuat method mematikan akun
    public void deactivateAccount() {
        //mengecek kondisi jika akun masih aktif/sudah tidak aktif
        if (isActive) {
            isActive = false;
            System.out.println("Akun " + name + " dinonaktifkan.");
        } else {
            System.out.println("Akun " + name + " sudah tidak aktif.");
        }
    }

    public boolean isActive() {
        return isActive;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + (isActive ? " (Active)" : " (Inactive)");
    }
}
