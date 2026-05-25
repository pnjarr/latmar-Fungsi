import java.util.Scanner;
public class latmarFungsi {

// Nomor 2
static boolean isGanjil(int angka) {
return angka % 2 != 0;
}

// Nomor 3
static int getNilaiMax(int[] arr) {
int max = arr[0];
for (int i = 1; i < arr.length; i++) {
    if (arr[i] > max) {
    max = arr[i];
    }
}
return max;
}

public static void main(String[] args) {
Scanner input = new Scanner(System.in);

// Nomor 2
System.out.print("Masukkan angka: ");
int angka = input.nextInt();

if (isGanjil(angka)) {
System.out.println("Bilangan ganjil");
} else {
System.out.println("Bilangan genap");
}

// Nomor 3
System.out.print("Berapa jumlah angka dalam array? ");
int jumlah = input.nextInt();

int[] data = new int[jumlah];
for (int i = 0; i < jumlah; i++) {
System.out.print("Masukkan angka ke-" + i + ": ");
data[i] = input.nextInt();
    }

    System.out.println("Nilai terbesar: " + getNilaiMax(data));

    }
}

