import java.util.Scanner; 

public class DiskonBelanja {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); 

        System.out.print("Masukkan total belanja Anda (Rp): ");
        double totalBelanja = input.nextDouble(); 

        double diskon = 0; 
        double jumlahDiskon = 0; 
        double totalBayar = 0; 

        if (totalBelanja >= 100000) {
            diskon = 0.50; 
        } else if (totalBelanja >= 80000) {
            diskon = 0.40; 
        } else if (totalBelanja >= 60000) {
            diskon = 0.30;
        } else if (totalBelanja >= 40000) {
            diskon = 0.25;
        } else {
            diskon = 0; 
        }
        

        
        jumlahDiskon = totalBelanja * diskon;

        
        totalBayar = totalBelanja - jumlahDiskon;

        System.out.println("----------------------------------------");
        System.out.println("Total Belanja       : Rp " + totalBelanja);
        System.out.println("Diskon (Persen)     : " + (diskon * 100) + "%");
        System.out.println("Jumlah Diskon       : Rp " + jumlahDiskon);
        System.out.println("Total yang Harus Dibayar: Rp " + totalBayar);
        System.out.println("----------------------------------------");

        input.close(); 
    }
}