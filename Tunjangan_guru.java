import java.util.Scanner;

public class Tunjangan_guru {
    public static void main(String[] args) {

        int gaji = gaji();
        int anak = anak();
        int tunjangan = 0;

        if (anak < 3) {

            tunjangan = gaji * 2 / 10;

        } else {

            tunjangan = gaji * 3 / 10;

        }

        System.out.println("Total anak: " + anak);
        System.out.println("Gaji kotor: " + gaji);
        System.out.println("Tunjangan yang didapat: " + tunjangan);

    }

    public static int anak() {

        System.out.println("Masukkan total anak: ");
        Scanner input = new Scanner(System.in);
        int totalanak = input.nextInt();
        return totalanak;

    }

    public static int gaji() {
        System.out.println("Masukkan Gaji: ");
        Scanner input = new Scanner(System.in);
        int kotor = input.nextInt();
        return kotor;

    }

}