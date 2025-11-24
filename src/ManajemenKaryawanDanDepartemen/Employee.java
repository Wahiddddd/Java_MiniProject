package ManajemenKaryawanDanDepartemen;

public class Employee {
    String name;
    String jabatan;
    double gaji;
    double kpi;

    //constructor
    public Employee(String name, String jabatan, double gaji, double kpi){
        this.name = name;
        this.jabatan = jabatan;
        setGaji(gaji); //karena butuh validasi(ada aturan) maka harus buat set dulu
        setKpi(kpi);
    }

    //getter and setter nama
    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    //getter setter jabatan
    public String getJabatan(){
        return jabatan;
    }

    public void setJabatan(String jabatan){
        this.jabatan = jabatan;
    }

    public double getGaji(){
        return gaji;
    }

    public void setGaji(double gaji){
        if (gaji >= 1_000_000){
            this.gaji = gaji;
        }else{
            System.out.println("Gaji tidak valid! minimal gaji adalah 1.000.000");
        }
    }

    public double getKpi(){
        return kpi;
    }

    //membuat setter kpi, Nilai KPI harus antara 0 - 100 untuk
    public void setKpi(double kpi){
        if (kpi >= 0 && kpi <= 100){
            this.kpi = kpi;
        }else{
            System.out.println("Nilai KPI harus antara 0 - 100 " + name);
        }
    }

    // Method untuk menilai kinerja
    public String cekKinerja() {
        if (kpi >= 85) return "Sangat Baik";
        else if (kpi >= 75) return "Baik";
        else return "Perlu Perbaikan";
    }

    @Override
    public String toString() {
        return name + " (" + jabatan + ") - KPI: " + kpi + " - " + cekKinerja();
    }
}
