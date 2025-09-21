public class EmployeeTest{
    public static void main (String[] args){
        // Membuat array Employee dengan 3 objek
        Employee[] staff = new Employee[3];
        staff[0] = new Employee("Antonio Rossi", 2000000, 1, 10, 1989);
        staff[1] = new Employee("Maria Bianchi", 2500000, 1, 12, 1991);
        staff[2] = new Employee("Isabel Vidal", 3000000, 1, 11, 1993);
        
        // Tampilkan data sebelum sorting
        System.out.println("Sebelum sorting:");
        for (int i = 0; i < staff.length; i++) {
            staff[i].print();
        }
        
        // Panggil method shell_sort dari class Sortable
        Sortable.shell_sort(staff);
        
        // Tampilkan data setelah sorting
        System.out.println("\nSetelah sorting (berdasarkan gaji):");
        for (int i = 0; i < staff.length; i++) {
            staff[i].print();
        }
    }
}