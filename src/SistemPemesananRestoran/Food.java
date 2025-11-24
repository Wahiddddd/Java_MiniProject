package SistemPemesananRestoran;

public class Food extends MenuItem{
    private String spicyLevel;
    Food(String name, double price, String spicyLevel){
        super(name, price);
        this.spicyLevel = spicyLevel;
    }

    public String getMakanan(){
        return spicyLevel;
    }

    public void setMakanan(String makanan){
        if (makanan != null){
            this.spicyLevel = makanan;
            System.out.println("Berhasil setMakanan");
        }else{
            System.out.println("Tidak boleh kosong");
        }
    }

    @Override
    public void displayInfo(){
        System.out.println(getName() + " - Rp : " + getPrice()+ ", Level : " + spicyLevel);
    }

}
