public class ManagerTest{
    public static void main (String[] args){
        // Membuat array Employee dengan campuran Employee dan Manager
        Employee[] staff = new Employee[3];
        staff[0] = new Employee("Antonio Rossi", 2000000, 1, 10, 1989);
        staff[1] = new Manager("Maria Bianchi", 2500000, 1, 12, 1991);
        staff[2] = new Employee("Isabel Vidal", 3000000, 1, 11, 1993);
        
        // Tampilkan data sebelum kenaikan gaji
        System.out.println("Sebelum kenaikan gaji:");
        for (int i = 0; i < 3; i++) staff[i].print();
        
        // Naikkan gaji semua staff sebesar 5%
        int i;
        for (i = 0; i < 3; i++) staff[i].raiseSalary(5);
        
        // Tampilkan data setelah kenaikan gaji
        System.out.println("\nSetelah kenaikan gaji (5%):");
        for (i = 0; i < 3; i++) staff[i].print();
        
        // Tampilkan data sebelum sorting
        System.out.println("\nSebelum sorting:");
        for (i = 0; i < 3; i++) staff[i].print();
        
        // Test sorting dengan campuran objek Employee dan Manager
        Sortable.shell_sort(staff);
        
        // Tampilkan data setelah sorting
        System.out.println("\nSetelah sorting (berdasarkan gaji):");
        for (i = 0; i < 3; i++) staff[i].print();
    }
}