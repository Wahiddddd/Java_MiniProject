package ManajemenKaryawanDanDepartemen;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Departement {
    private String nameDep;
    private List<Employee> employees;

    //buat constructor
    public Departement(String nameDep){
        this.nameDep = nameDep;
        this.employees= new ArrayList<>();
    }

    //getter nameDep
    public String getNameDep(){
        return nameDep;
    }

    //menambahkan karyawan
    public void addEmployee(Employee e){
        employees.add(e);
    }

    //membuat getter employees
    public List<Employee> getEmployees(){
        return employees;
    }

    //hitung KPI rata rata per departemen
    public double getAvarageKPI(){
        //buat kondisi jika kpi kosong
        if (employees.isEmpty()){
            return 0;
        }
        //menghitung total dari kpi
        int total = 0;
        for (Employee e: employees){
            total += e.getKpi();
        }
        return total/ employees.size();
    }

    //Tampilkan top perform
    public Employee getTopPerform(){
        return employees.stream().max(Comparator.comparingDouble(Employee::getKpi)).orElse(null);
    }

    // Cetak seluruh data
    public void printDepartmentInfo() {
        System.out.println("\n=== Departemen: " + nameDep + " ===");
        for (Employee e : employees) {
            System.out.println(e);
        }
        System.out.println("Rata-rata KPI Departemen: " + getAvarageKPI());
        Employee top = getTopPerform();
        if (top != null)
            System.out.println("Top Performer: " + top.getName() + " (" + top.getKpi() + ")");
    }
}
