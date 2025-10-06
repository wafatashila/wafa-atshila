import java.util.Scanner;

public class kasirsederhanawafa {
    public static void main(String[] args) {
        String namabarang;
        int jumlahbarang;
        double hargasatuan;
        double totalbelanja;

        Scanner input = new Scanner(System.in);
        System.out.print("Isikan nama barang: ");
        namabarang = input.nextLine();
        System.out.print("Isikan jumlah barang: ");
        jumlahbarang = input.nextInt();
        System.out.print("Isikan harga satuan: ");
        hargasatuan = input.nextDouble();

        totalbelanja = jumlahbarang * hargasatuan;

        System.out.println("Anda membeli " + jumlahbarang + " " + namabarang + " dengan harga satuan " + hargasatuan + " dan total belanja Rp" + totalbelanja);
    }
}
    