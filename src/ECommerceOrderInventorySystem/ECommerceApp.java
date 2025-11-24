package ECommerceOrderInventorySystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ECommerceApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Data dummy
        List<Customer> customers = new ArrayList<>();
        customers.add(new Customer(1, "Wahid", "wahid@mail.com"));
        customers.add(new Customer(2, "Budi", "budi@mail.com"));

        List<Product> products = new ArrayList<>();
        products.add(new SimpleProduct(1, "Laptop Asus", 8_500_000, 5, CategoryProduk.ELEKTRONIK));
        products.add(new SpecialProduct(2, "Smartphone Promo", 3_000_000, 10, CategoryProduk.ELEKTRONIK, 10)); // diskon 10%
        products.add(new SimpleProduct(3, "T-Shirt", 200_000, 20, CategoryProduk.PAKAIAN));

        InventoryService inventoryService = new InventoryService();
        OrderService orderService = new OrderService(inventoryService);

        System.out.println("=== E-COMMERCE SYSTEM ===");

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Pilih Customer");
            System.out.println("2. Tambah ke Keranjang");
            System.out.println("3. Checkout");
            System.out.println("4. Lihat Riwayat Order");
            System.out.println("5. Lihat Produk");
            System.out.println("6. Restock Produk (admin)");
            System.out.println("0. Keluar");

            System.out.print("Pilih menu: ");
            int menu = scanner.nextInt();
            scanner.nextLine(); // flush

            switch (menu) {
                case 1 -> {
                    System.out.println("Pilih Customer:");
                    for (Customer c : customers) {
                        System.out.println(c.getId() + ". " + c.getName());
                    }
                    System.out.print("ID Customer: ");
                    int cid = scanner.nextInt();
                    scanner.nextLine();
                    Customer selected = customers.stream()
                            .filter(c -> c.getId() == cid)
                            .findFirst()
                            .orElse(null);
                    if (selected == null) {
                        System.out.println("Customer tidak ditemukan.");
                    } else {
                        System.out.println("Customer “" + selected.getName() + "” dipilih.");
                        // Simpan customer aktif
                        currentCustomer = selected;
                    }
                }

                case 2 -> {
                    if (currentCustomer == null) {
                        System.out.println("Pilih customer dulu (menu 1).");
                        break;
                    }
                    System.out.println("Daftar Produk:");
                    for (Product p : products) {
                        System.out.println(p.getId() + ". " + p.getName()
                                + " | Harga: " + p.getFinalPrice()
                                + " | Stok: " + p.getStock());
                    }
                    System.out.print("Masukkan ID Produk: ");
                    int pid = scanner.nextInt();
                    System.out.print("Jumlah: ");
                    int qty = scanner.nextInt();
                    Product prod = products.stream()
                            .filter(p -> p.getId() == pid)
                            .findFirst()
                            .orElse(null);
                    if (prod == null) {
                        System.out.println("Produk tidak ditemukan.");
                    } else {
                        currentCustomer.addToCart(prod, qty);
                        System.out.println("Produk ditambahkan ke keranjang.");
                    }
                }

                case 3 -> {
                    if (currentCustomer == null) {
                        System.out.println("Pilih customer dulu (menu 1).");
                        break;
                    }
                    System.out.println("Metode pembayaran:");
                    System.out.println("1. Cash");
                    System.out.println("2. Kartu Kredit");
                    System.out.print("Pilih: ");
                    int pm = scanner.nextInt();
                    PaymentMethod paymentMethod;
                    if (pm == 1) {
                        paymentMethod = new CashPayment();
                    } else {
                        System.out.print("Masukkan nomor kartu: ");
                        String card = scanner.next();
                        paymentMethod = new CreditCardPayment(card);
                    }

                    try {
                        Order order = orderService.checkout(currentCustomer, paymentMethod);
                        System.out.println("Checkout berhasil. Order ID: " + order.getOrderId());
                        order.printInvoice();
                    } catch (OutOfStockException e) {
                        System.out.println("Gagal checkout: " + e.getMessage());
                    } catch (IllegalStateException e) {
                        System.out.println("Gagal checkout: " + e.getMessage());
                    }
                }

                case 4 -> {
                    if (currentCustomer == null) {
                        System.out.println("Pilih customer dulu (menu 1).");
                        break;
                    }
                    System.out.println("Riwayat Order untuk “" + currentCustomer.getName() + "”: ");
                    for (Order o : currentCustomer.getOrderHistory()) {
                        System.out.println(" - Order ID: " + o.getOrderId()
                                + " | Status: " + o.getStatus()
                                + " | Total: " + o.calculateFinalTotal());
                    }
                }

                case 5 -> {
                    System.out.println("Daftar Produk:");
                    for (Product p : products) {
                        System.out.println(p);
                    }
                }

                case 6 -> {
                    // fitur restock sederhana
                    System.out.println("Admin Restock Produk:");
                    for (Product p : products) {
                        System.out.println(p.getId() + ". " + p.getName() + " (stok: " + p.getStock() + ")");
                    }
                    System.out.print("Masukkan ID Produk: ");
                    int pid2 = scanner.nextInt();
                    System.out.print("Jumlah ditambahkan: ");
                    int add = scanner.nextInt();
                    Product prod2 = products.stream()
                            .filter(p -> p.getId() == pid2)
                            .findFirst()
                            .orElse(null);
                    if (prod2 != null) {
                        inventoryService.restock(prod2, add);
                        System.out.println("Stok sekarang: " + prod2.getStock());
                    } else {
                        System.out.println("Produk tidak ditemukan.");
                    }
                }

                case 0 -> {
                    System.out.println("Terima kasih, sampai jumpa!");
                    scanner.close();
                    return;
                }

                default -> System.out.println("Pilihan tidak valid.");
            }
        }
    }

    // Simpan customer aktif di static agar bisa digunakan di menu
    private static Customer currentCustomer = null;
}
