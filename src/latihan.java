public class latihan {
    
    public static void main(String[] args) {
        int nilai = 10;
        String pesan = " ", jumlah= " ";

        if (nilai>2){
            jumlah = "lebih besar dari 2";
            if(nilai % 2 == 0){
                pesan = "bilangan genap";
            }else{
                pesan = "bilangan ganjil";
            }
            System.out.println(jumlah+ "dan" +pesan);
        }else{
            jumlah = "lebih kecil dari 2";
        }

    }
}
