import java.util.Scanner;

public class SoalSulit1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int Banyaksiswa;
        int TotalNilai = 0;
        int Nilai = 0;

        //Masukkan Jumlah Siswa
        System.out.println("Masukkan Banyak Siswa");
        Banyaksiswa = input.nextInt();

        //Perulangan Data Nilai
        for (int i = 1; i <= Banyaksiswa; i++) {
            System.out.print("Masukkan nilai siswa ke " + i + " : ");
            Nilai = input.nextInt();
            TotalNilai += Nilai;
        }

        //Menghitung Rata Rata
        double RataRata = TotalNilai/Banyaksiswa;
        System.out.println("Rata - Rata Dari " + Banyaksiswa + " Siswa Adalah : " + RataRata);


        input.close();
    }
}