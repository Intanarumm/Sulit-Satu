import java.util.Scanner;

public class RataSiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("======Rata rata nilai ujian produktif======");
        System.out.println("Masukkan Jumlah siswa");
        int jumlah = input.nextInt();
        int temp = 0;
        for (int i= 1 ; i<= jumlah ; i++) {
            System.out.println("Nilai siswa ke-" + i);
            int nilai = input.nextInt();
            temp += nilai; 
        }
        System.out.println("Rata-rata nilai ujian " + jumlah + " siswa adalah: " + temp/jumlah);


    }
    
}
