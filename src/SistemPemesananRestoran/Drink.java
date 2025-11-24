package SistemPemesananRestoran;

public class Drink extends MenuItem{
    private String size;
    Drink(String name, double price, String size){
        super(name,price);
        this.size = size;
    }

    public String getMinuman(){
        return size;
    }

    public void setMinuman(String minuman){
        if(minuman != null){
            this.size = minuman;
            System.out.println("Berhasil setMinuman");
        }else{
            System.out.println("Tidak boleh kosong");
        }
    }

    @Override
    public void displayInfo(){
        System.out.println(getName() + " - Rp : " + getPrice()+ ", Size: " + size);
    }
}
