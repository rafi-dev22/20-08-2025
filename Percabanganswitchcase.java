import java.util.Scanner;
public class Percabanganswitchcase {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Masukan Warna Lampu");
        String lampu = input.next();

        switch (lampu) {
            case "merah":
            System.out.println("Anda harus berhenti");
                break;
        case "kuning" :
        System.out.println("Hati hati di jalan");
        break;
        case "Hijau" :
        System.out.println("Jalan sono");
        break;
            default:
            System.out.println("Woi salah");
                break;
        }
    }
    
}
