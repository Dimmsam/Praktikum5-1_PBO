abstract class Sortable{
    public abstract int compare(Sortable b);
    
    public static void shell_sort(Sortable[] a){
        int n = a.length;
        // Mulai dengan gap besar, kemudian kurangi gap secara bertahap
        for (int gap = n/2; gap > 0; gap /= 2) {
            // Lakukan insertion sort dengan gap untuk ukuran gap ini
            for (int i = gap; i < n; i++) {
                // Simpan a[i] dalam temp dan buat lubang di posisi i
                Sortable temp = a[i];
                
                // Geser elemen-elemen yang sudah ter-sort dengan gap ke atas sampai lokasi yang tepat untuk a[i] ditemukan
                int j;
                for (j = i; j >= gap && a[j - gap].compare(temp) > 0; j -= gap) {
                    a[j] = a[j - gap];
                }
                
                // Letakkan temp (a[i] yang asli) di lokasi yang benar
                a[j] = temp;
            }
        }
    }
}