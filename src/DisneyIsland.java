import java.util.Scanner;

public class DisneyIsland {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input umur dan tinggi badan
        System.out.print("Masukkan umur anak (tahun): ");
        int umur = input.nextInt();

        System.out.print("Masukkan tinggi badan anak (cm): ");
        int tinggi = input.nextInt();

        int tarif = 0;

        // Kondisi percabangan sesuai soal
        if (umur < 1) {
            System.out.println("Dilarang masuk");
        } else if (umur < 3) { // umur 1-2
            tarif = 30000;
            if (tinggi > 70) {
                tarif += 10000;
            }
            System.out.println("Tarif = Rp " + tarif);
        } else if (umur < 7) { // umur 3-6
            tarif = 40000;
            if (tinggi > 120) {
                tarif += 15000;
            }
            System.out.println("Tarif = Rp " + tarif);
        } else if (umur < 10) { // umur 7-9
            tarif = 50000;
            if (tinggi > 150) {
                tarif += 20000;
            }
            System.out.println("Tarif = Rp " + tarif);
        } else { // umur >= 10
            tarif = 80000;
            System.out.println("Tarif = Rp " + tarif);
        }

        input.close();
    }
}