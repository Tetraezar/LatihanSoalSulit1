import java.util.Scanner;

public class SoalSulit1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);                <----------- Scanner lagi yeyyy
        int Banyaksiswa;                                       <----------- Variabel untuk program
        int TotalNilai = 0;
        int Nilai = 0;

        //Masukkan Jumlah Siswa                                  <------------ sout dengan scanner tentang banyaknya siswa dalam data
        System.out.println("Masukkan Banyak Siswa");
        Banyaksiswa = input.nextInt();

        //Perulangan Data Nilai                                  <------------ Perulangan data untuk nilai rata rata, jadi nanti akan memasukkan nilai siswa sebanyak jumlah yang diinputkan di atas
        for (int i = 1; i <= Banyaksiswa; i++) {
            System.out.print("Masukkan nilai siswa ke " + i + " : ");
            Nilai = input.nextInt();
            TotalNilai += Nilai;
        }

        //Menghitung Rata Rata                                  <------------ Lalu menghitung rata rata akhirnya disini
        double RataRata = TotalNilai/Banyaksiswa;
        System.out.println("Rata - Rata Dari " + Banyaksiswa + " Siswa Adalah : " + RataRata);


        input.close();
    }
}<img width="1920" height="1200" alt="Screenshot 2025-11-03 141535" src="https://github.com/user-attachments/assets/9328004f-62c0-4484-87cb-4e462afcaf1b" /> <----------- SS Output
