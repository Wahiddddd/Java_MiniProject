package SistemPemesananRestoran;

public class MenuItem {
    private String name;
    private double price;

    MenuItem(String name, double price){
        this.name = name;
        this.price = price;
    }

    //membuat setter getter
    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price){
        if (price > 10000){
            this.price = price;
            System.out.println("Berhasil setPrice");
        }else {
            System.out.println("Harga harus diatas 10.000");
        }
    }

    public void displayInfo(){
        System.out.println(name + " - Rp " + price);
    }
}
