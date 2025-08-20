import java.util.Scanner;
public class Perhitungandiskon {
    public static void main(String[] args) {
        double totalbeli,diskon,hargaakhir,bayar,kembalian;

        Scanner input = new Scanner (System.in);
        System.out.println("Masukan Total Pembelian anda");
        totalbeli = input.nextDouble();

        if(totalbeli > 600000){
            System.out.println("Mendapat diskon 20%");
            diskon = (0.2)*totalbeli;
        }else if(totalbeli > 300000){
            System.out.println("Mendapat diskon 15%");
        diskon = (0.15)*totalbeli;
    }else if(totalbeli > 100000){
        System.out.println("Mendapat diskon 10%");
        diskon = (0.10)*totalbeli;
    }else{
        System.out.println("Tidak ada diskon");
        diskon=0;
    }
hargaakhir = totalbeli - diskon;
System.out.println("Harga Akhir " +hargaakhir);
System.out.println("Masukan pembayaran ");
bayar = input.nextDouble();
kembalian = bayar-hargaakhir;
System.out.println("Kembalian anda " +kembalian);


    }
}
