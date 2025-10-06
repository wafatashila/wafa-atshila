import java.util.Scanner; 

public class TarifHarga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int tarifdasar = 0;
        int tariftambahan = 0;
        String keterangan = "";

        System.out.println(" --- Tarif Harga Disney Island ---");

        System.out.println(" Masukan Umur pengunjung : ");
        int umur = input.nextInt();

        System.out.println("Masukan Tinggi Badan pengunjung : " );
        int tinggibadan = input.nextInt();

    if (umur <1){
        keterangan = "dilarang masuk";

    } else if (umur <3) {
        tarifdasar = 30000;
        keterangan = "Tarif Dasar : Rp 30.000";
        
        if (tinggibadan >70) {
        tariftambahan = 10000;
        keterangan = "+ tambah tinggi (> 70) : Rp 10.000";
        }

    } else if (umur <7){
        tarifdasar = 40000;
        keterangan = "Tarif Dasar : Rp 40.000";
        
        if (tinggibadan >120){
        tariftambahan = 15000;
        keterangan = "+ tambah tinggi (> 120) : Rp 15.000";
        }
    } else if (umur <10) {
        tarifdasar = 50000;
        keterangan = " Tarif Dasar :  Rp 50.000";

        if (tinggibadan >150){
        tariftambahan = 20000;
        keterangan = "+ tambah tinggi (> 150) : Rp 20.000";
        }
    } else {
        tarifdasar = 80000;
        keterangan = "tarif dasar : 80.000 (10 tahun ke atas)"; 
    }
       int totaltarif = tarifdasar + tariftambahan; 

       System.out.println("-----------------------------------");
       System.out.println("umur :" + umur + "tahun");
       System.out.println("tinggi badan :" + tinggibadan + "cm");
       System.out.println("-----------------------------------");

       if (keterangan.contains("dilarang masuk")) {
            System.out.println("**STATUS: " + keterangan + "**");
        } else {
            System.out.println("Rincian: " + keterangan);
            System.out.println("TOTAL TARIF: Rp " + totaltarif);
        }

        input.close();
 
    }
}
