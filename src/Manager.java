import java.util.Calendar;
import java.util.GregorianCalendar;

class Manager extends Employee{
    // Constructor untuk membuat objek Manager
    public Manager (String n, double s, int d, int m, int y){
        super(n, s, d, m, y);  // Panggil constructor parent class (Employee)
        secretaryName = "";
    }
    
    // Override method raiseSalary dengan bonus berdasarkan masa kerja
    public void raiseSalary(double byPercent){
        // Tambahkan bonus 0.5% untuk setiap tahun masa kerja
        GregorianCalendar todaysDate = new GregorianCalendar();
        int currentYear = todaysDate.get(Calendar.YEAR);
        double bonus = 0.5 * (currentYear - hireYear());
        super.raiseSalary(byPercent + bonus);  // Panggil method parent dengan bonus
    }
    
    // Method untuk mendapatkan nama sekretaris
    public String getSecretaryName(){
        return secretaryName;
    }
    
    // Atribut private untuk nama sekretaris
    private String secretaryName;
}