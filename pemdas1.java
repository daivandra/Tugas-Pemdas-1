import java.util.Scanner;

public class pemdas1{
    public static void main(String[] args) {
        double massa, kecepatan, ketinggian, potensial, kinetik, mekanik;
        Scanner input = new Scanner(System.in);
        System.out.print("Masukan Massa : ");
        massa = input.nextDouble();
        System.out.print("Masukan Kecepatan : ");
        kecepatan = input.nextDouble();
        System.out.print("Masukan Ketinggian : ");
        ketinggian = input.nextDouble();

        potensial = massa*10*ketinggian;
        kinetik = massa*kecepatan*kecepatan*1/2;
        mekanik = potensial+kinetik;

        System.out.println("Energi Potensial = " + potensial);
        System.out.println("Energi Kinetik = " + kinetik);
        System.out.println("Energi Mekanik = " + mekanik);
    }
}

