class Employee extends Sortable{
    // Constructor untuk membuat objek Employee
    public Employee(String n, double s, int day, int month, int year){
        name = n;
        salary = s;
        hireday = day;
        hiremonth = month;
        hireyear = year;
    }
    
    // Method untuk mencetak informasi employee
    public void print(){
        System.out.println(name + " " + salary + " " + hireYear());
    }
    
    // Method untuk menaikkan gaji berdasarkan persentase
    public void raiseSalary(double byPercent){
        salary *= 1 + byPercent / 100;
    }
    
    // Method untuk mendapatkan tahun mulai kerja
    public int hireYear(){
        return hireyear;
    }
    
    // Atribut private untuk data employee
    private String name;
    private double salary;
    private int hireday;
    private int hiremonth;
    private int hireyear;

    // Implementasi method compare dari abstract class Sortable
    // Membandingkan employee berdasarkan gaji
    public int compare(Sortable b){
        Employee eb = (Employee) b;
        if (salary<eb.salary) return -1;  // Gaji lebih kecil
        if (salary>eb.salary) return +1;  // Gaji lebih besar
        return 0;                         // Gaji sama
    }
}
