import java.util.Arrays;

/**
 * ArrayOperations
 * ----------------
 * Kumpulan operasi dasar pada array primitif (int[]):
 * traversal, pencarian (linear & binary), penyisipan, dan penghapusan.
 *
 * Catatan penting:
 * - Array di Java memiliki ukuran tetap (fixed-size), sehingga operasi
 *   insert() dan delete() TIDAK bisa mengubah array asli secara langsung.
 *   Kedua method ini selalu membuat array baru dengan ukuran berbeda,
 *   lalu menyalin isi array lama ke array baru menggunakan
 *   System.arraycopy() (kompleksitas waktu O(n)).
 */
public class ArrayOperations {

    /**
     * Menampilkan seluruh isi array ke console.
     * Kompleksitas: O(n)
     */
    public static void traversal(int[] arr) {
        System.out.println(Arrays.toString(arr));
    }

    /**
     * Pencarian linear: mengecek elemen satu per satu dari indeks 0.
     * Cocok untuk array yang belum terurut.
     * Kompleksitas: O(n)
     *
     * @return indeks elemen jika ditemukan, -1 jika tidak ditemukan
     */
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Pencarian biner: membagi dua ruang pencarian setiap iterasi.
     * SYARAT: array harus sudah terurut (ascending) sebelum dipanggil.
     * Kompleksitas: O(log n) — jauh lebih cepat dari linear search
     * untuk data yang besar, tetapi tidak berlaku jika data belum terurut.
     *
     * @return indeks elemen jika ditemukan, -1 jika tidak ditemukan
     */
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == target)
                return mid;
            else if (arr[mid] < target)
                left = mid + 1;
            else
                right = mid - 1;
        }

        return -1;
    }

    /**
     * Menyisipkan value pada posisi tertentu.
     * Karena array berukuran tetap, method ini membuat array baru
     * berukuran (arr.length + 1), menyalin elemen sebelum posisi,
     * menaruh value baru, lalu menyalin sisa elemen setelah posisi.
     * Kompleksitas: O(n) karena proses penyalinan.
     *
     * @param position indeks tempat value baru disisipkan (0-based, valid: 0..arr.length)
     */
    public static int[] insert(int[] arr, int value, int position) {
        if (position < 0 || position > arr.length) {
            throw new IllegalArgumentException("Posisi insert tidak valid: " + position);
        }

        int[] newArr = new int[arr.length + 1];

        // salin elemen sebelum posisi sisip
        System.arraycopy(arr, 0, newArr, 0, position);

        // taruh elemen baru di posisi yang diminta
        newArr[position] = value;

        // salin sisa elemen (setelah posisi sisip) yang bergeser satu ke kanan
        System.arraycopy(arr, position, newArr, position + 1,
                arr.length - position);

        return newArr;
    }

    /**
     * Menghapus elemen pada posisi (indeks) tertentu.
     * Sama seperti insert(), method ini membuat array baru
     * berukuran (arr.length - 1) karena array tidak bisa mengecil sendiri.
     * Kompleksitas: O(n) karena proses penyalinan.
     *
     * @param position indeks elemen yang akan dihapus (0-based, valid: 0..arr.length-1)
     */
    public static int[] delete(int[] arr, int position) {
        if (position < 0 || position >= arr.length) {
            throw new IllegalArgumentException("Posisi delete tidak valid: " + position);
        }

        int[] newArr = new int[arr.length - 1];

        // salin elemen sebelum posisi yang dihapus
        System.arraycopy(arr, 0, newArr, 0, position);

        // salin elemen setelah posisi yang dihapus, bergeser satu ke kiri
        System.arraycopy(arr, position + 1, newArr, position,
                arr.length - position - 1);

        return newArr;
    }
}
