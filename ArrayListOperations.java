import java.util.ArrayList;
import java.util.Collections;

/**
 * ArrayListOperations
 * --------------------
 * Kumpulan operasi dasar pada ArrayList<Integer>:
 * menambah elemen, menghapus elemen, pencarian, dan pengurutan.
 *
 * Keunggulan ArrayList dibanding array biasa: ukurannya dinamis,
 * sehingga tidak perlu membuat "array baru" setiap kali menambah
 * atau menghapus elemen seperti pada ArrayOperations.
 */
public class ArrayListOperations {

    /**
     * Menambahkan value ke akhir ArrayList.
     * Kompleksitas: amortized O(1).
     */
    public static void addElement(ArrayList<Integer> list, int value) {
        list.add(value);
    }

    /**
     * Menambahkan value pada posisi (indeks) tertentu.
     * Kompleksitas: O(n) karena elemen setelah posisi harus digeser,
     * mirip seperti insert() pada array, tapi dilakukan otomatis oleh JVM.
     */
    public static void addElementAt(ArrayList<Integer> list, int index, int value) {
        list.add(index, value);
    }

    /**
     * Menghapus elemen berdasarkan POSISI/INDEKS.
     * Kompleksitas: O(n) karena elemen setelahnya harus digeser ke kiri.
     *
     * PENTING: gunakan method ini (bukan removeElement) jika yang ingin
     * dihapus adalah elemen pada indeks tertentu.
     */
    public static void removeByIndex(ArrayList<Integer> list, int index) {
        list.remove(index);
    }

    /**
     * Menghapus elemen berdasarkan NILAI (value), bukan indeks.
     * Kompleksitas: O(n) — perlu mencari dulu posisi value tersebut.
     *
     * Catatan penting (autoboxing pitfall di Java):
     * ArrayList.remove() punya dua overload, yaitu remove(int index)
     * dan remove(Object o). Karena parameter method ini bertipe
     * Integer (objek, bukan primitif int), maka list.remove(value)
     * otomatis memanggil overload remove(Object) -> menghapus
     * berdasarkan NILAI, bukan berdasarkan indeks. Inilah sebabnya
     * kita pisahkan menjadi dua method (removeByIndex & removeByValue)
     * agar tidak ambigu / tidak salah pakai.
     */
    public static void removeByValue(ArrayList<Integer> list, Integer value) {
        list.remove(value);
    }

    /**
     * Mencari indeks dari elemen target di dalam ArrayList.
     * Kompleksitas: O(n), sama seperti linear search pada array.
     *
     * @return indeks elemen jika ditemukan, -1 jika tidak ditemukan
     */
    public static int searchElement(ArrayList<Integer> list, int target) {
        return list.indexOf(target);
    }

    /**
     * Mengurutkan elemen ArrayList secara ascending menggunakan
     * Collections.sort() (implementasi TimSort, O(n log n)).
     */
    public static void sortList(ArrayList<Integer> list) {
        Collections.sort(list);
    }

    /**
     * Menampilkan seluruh isi ArrayList ke console.
     * Kompleksitas: O(n)
     */
    public static void traversal(ArrayList<Integer> list) {
        System.out.println(list);
    }
}
