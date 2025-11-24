package ManajemenKaryawanDanDepartemen;

import java.util.ArrayList;
import java.util.List;

public class MainManajemenKaryawanDepartement {
    static void main(String[] args) {
        //membuat beberapa departemen
        Departement it = new Departement("IT");
        Departement hr = new Departement("HR");
        Departement finance = new Departement("Finance");

        //menambahkan karyawan ke departemen IT
        it.addEmployee(new Employee("Wahid", "Backend", 7_000_000, 80));
        it.addEmployee(new Employee("Kevin", "FrontEnd", 7_000_000, 70));
        it.addEmployee(new Employee("Andy", "BackendSenior", 19_000_000, 90));

        //menambahkan karyawan ke departemen hr
        hr.addEmployee(new Employee("Cici", "HR Manager", 6_000_000, 88));
        hr.addEmployee(new Employee("Dina", "Recruiter", 3_200_000, 77));

        //menambahkan karyawan ke departemen finance
        finance.addEmployee(new Employee("Joshua", "Finance Manager", 10_000_000, 75));
        finance.addEmployee(new Employee("Ikhlas", "Accountant", 7_000_000, 86));

        //simpan semua departemen ke perusaan
        List<Departement> allDept = new ArrayList<>();
        allDept.add(it);
        allDept.add(hr);
        allDept.add(finance);

        //tampilkan semua data
        for (Departement dept : allDept){
            dept.printDepartmentInfo();
        }

        //hitung rata rata perusahaan
        double totalKpi = 0;
        int totalEmployee = 0;
        for (Departement dept : allDept) {
            for (Employee e : dept.getEmployees()) {
                totalKpi += e.getKpi();
                totalEmployee++;
            }
        }
        System.out.println("\n=== Statistik Perusahaan ===");
        System.out.println("Total Karyawan: " + totalEmployee);
        System.out.println("Rata-rata KPI Perusahaan: " + (totalKpi / totalEmployee));

    }
}
