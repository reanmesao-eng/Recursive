public class TugasASL {

    // Jawaban No. 3: Metode cetakBintang
    public static void cetakBintang(int n) {
        if (n == 0) {
            return;
        }
        System.out.println("*");
        cetakBintang(n - 1); // rekursif
    }

    public static void cetakNaik(int n) {
        if (n == 0) {
            return; // 
        }
        cetakNaik(n - 1); // Rekursif Terlebih dahulu setekah itu--
        System.out.println(n); // Baru mencetak angka
    }

    // Program Utama untuk hasil dari no,3 dan no.4
    public static void main(String[] args) {
        System.out.println("NO. 3");
        cetakBintang(5);

        System.out.println("\nNO. 4");
        cetakNaik(5);
    }
}