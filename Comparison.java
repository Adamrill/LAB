import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/**
 * Comparison
 * ----------
 * Kelas utama (main) yang menjalankan dan membandingkan operasi dasar
 * pada Array (int[]) dan ArrayList<Integer>: traversal, pencarian
 * (linear & binary), penyisipan, penghapusan, pengurutan, serta
 * mengukur waktu eksekusinya menggunakan System.nanoTime().
 */
public class Comparison {

    public static void main(String[] args) {

        // Data Awal
        int[] array = {10, 20, 30, 40, 50};

        ArrayList<Integer> arrayList = new ArrayList<>(
                Arrays.asList(10, 20, 30, 40, 50));

        // Menampilkan menggunakan traversal
        System.out.print("Array Traversal: ");
        ArrayOperations.traversal(array);

        System.out.print("ArrayList Traversal: ");
        ArrayListOperations.traversal(arrayList);

        // Melakukan Pencarian: Linear Search vs Binary Search
        // array & arrayList masih terurut ascending, jadi binary search valid.
        long start = System.nanoTime();
        int arrayLinearIndex = ArrayOperations.linearSearch(array, 30);
        long end = System.nanoTime();
        double arrayLinearTime = (end - start) / 1_000_000.0;

        start = System.nanoTime();
        int listIndex = ArrayListOperations.searchElement(arrayList, 30);
        end = System.nanoTime();
        double listSearchTime = (end - start) / 1_000_000.0;

        start = System.nanoTime();
        int arrayBinaryIndex = ArrayOperations.binarySearch(array, 30);
        end = System.nanoTime();
        double arrayBinaryTime = (end - start) / 1_000_000.0;

        System.out.println("\nPencarian 30 dalam Array (linear search): Ditemukan di indeks "
                + arrayLinearIndex);
        System.out.println("Pencarian 30 dalam Array (binary search): Ditemukan di indeks "
                + arrayBinaryIndex);
        System.out.println("Pencarian 30 dalam ArrayList: Ditemukan di indeks "
                + listIndex);

        // Insert data array
        array = ArrayOperations.insert(array, 25, 2);
        ArrayListOperations.addElementAt(arrayList, 2, 25);

        System.out.println("\nArray setelah insert 25:");
        System.out.println(Arrays.toString(array));

        System.out.println("ArrayList setelah insert 25:");
        System.out.println(arrayList);

        // Hapus data array
        array = ArrayOperations.delete(array, 2);
        ArrayListOperations.removeByIndex(arrayList, 2);

        System.out.println("\nArray setelah delete indeks 2:");
        System.out.println(Arrays.toString(array));

        System.out.println("ArrayList setelah delete indeks 2:");
        System.out.println(arrayList);

        // Sorting ArrayList
        ArrayListOperations.addElement(arrayList, 15);
        ArrayListOperations.addElement(arrayList, 5);

        ArrayListOperations.sortList(arrayList);

        System.out.println("\nArrayList setelah sorting:");
        System.out.println(arrayList);

        // PERFORMANCE TEST (DATA BESAR)
        int size = 1000;
        int middle = size / 2;

        int[] bigArray = new int[size];
        ArrayList<Integer> bigList = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            bigArray[i] = i;
            ArrayListOperations.addElement(bigList, i);
        }

        // Search: linear (Array & ArrayList) vs binary (Array & Collections.binarySearch)
        start = System.nanoTime();
        ArrayOperations.linearSearch(bigArray, size - 1);
        end = System.nanoTime();
        double bigArrayLinearSearch = (end - start) / 1_000_000.0;

        start = System.nanoTime();
        bigList.indexOf(size - 1);
        end = System.nanoTime();
        double bigListLinearSearch = (end - start) / 1_000_000.0;

        start = System.nanoTime();
        ArrayOperations.binarySearch(bigArray, size - 1);
        end = System.nanoTime();
        double bigArrayBinarySearch = (end - start) / 1_000_000.0;

        start = System.nanoTime();
        Collections.binarySearch(bigList, size - 1);
        end = System.nanoTime();
        double bigListBinarySearch = (end - start) / 1_000_000.0;

        // Tambah data ditengah
        int[] arrayForInsert = Arrays.copyOf(bigArray, bigArray.length);
        start = System.nanoTime();
        arrayForInsert = ArrayOperations.insert(arrayForInsert, 12345, middle);
        end = System.nanoTime();
        double bigArrayInsert = (end - start) / 1_000_000.0;

        ArrayList<Integer> listForInsert = new ArrayList<>(bigList);
        start = System.nanoTime();
        ArrayListOperations.addElementAt(listForInsert, middle, 12345);
        end = System.nanoTime();
        double bigListInsert = (end - start) / 1_000_000.0;

        // Hapus di tengah
        int[] arrayForDelete = Arrays.copyOf(bigArray, bigArray.length);
        start = System.nanoTime();
        arrayForDelete = ArrayOperations.delete(arrayForDelete, middle);
        end = System.nanoTime();
        double bigArrayDelete = (end - start) / 1_000_000.0;

        ArrayList<Integer> listForDelete = new ArrayList<>(bigList);
        start = System.nanoTime();
        ArrayListOperations.removeByIndex(listForDelete, middle);
        end = System.nanoTime();
        double bigListDelete = (end - start) / 1_000_000.0;

        // Tabel hasil
        System.out.println("\n======================================");
        System.out.println("PERBANDINGAN KINERJA (n = " + size + ")");
        System.out.println("======================================");

        System.out.printf("%-25s %-15s %-15s%n",
                "Operasi", "Array(ms)", "ArrayList(ms)");

        System.out.printf("%-25s %-15.4f %-15.4f%n",
                "Search (linear)", bigArrayLinearSearch, bigListLinearSearch);
        System.out.printf("%-25s %-15.4f %-15.4f%n",
                "Search (binary)", bigArrayBinarySearch, bigListBinarySearch);
        System.out.printf("%-25s %-15.4f %-15.4f%n",
                "Insert (tengah)", bigArrayInsert, bigListInsert);
        System.out.printf("%-25s %-15.4f %-15.4f%n",
                "Delete (tengah)", bigArrayDelete, bigListDelete);
    }
}
