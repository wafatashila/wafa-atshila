import java.util.Scanner;

public class PenentuNilaiHuruf {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in); 

        System.out.print("Masukkan nilai angka: ");
        int nilaiAngka = input.nextInt(); 

        char nilaiHuruf; 

        if (nilaiAngka >= 90) {
            nilaiHuruf = 'A';
        } else if (nilaiAngka >= 80) {
            nilaiHuruf = 'B';
        } else if (nilaiAngka >= 70) {
            nilaiHuruf = 'C';
        } else if (nilaiAngka >= 60) {
            nilaiHuruf = 'D';
        } else {
            nilaiHuruf = 'E';
        }

        System.out.println("Nilai huruf Anda adalah: " + nilaiHuruf);

        input.close(); 
    }
}
