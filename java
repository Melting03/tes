public class Postest {
            public static void main(String[] args) {
           // Mendefinisikan pi sebagai konstanta
           final double PI = 3.14;

           // Mendefinisikan jari-jari sebagai variabel
           double jarijari = 7.0; 

           // Menghitung luas lingkaran
           // Rumus: π * r^2
           double luas = PI * jarijari * jarijari;

           // Menghitung keliling lingkaran
           // Rumus: 2 * π * r
           double keliling = 2 * PI * jarijari;

           // Menampilkan hasil ke konsol
           System.out.println("--- Menghitung Luas dan Keliling Lingkaran ---");
           System.out.println("Jari-jari Lingkaran: " + jarijari);
           System.out.println("----------------------------------------------------");
           System.out.println("Luas Lingkaran      : " + luas);
           System.out.println("Keliling Lingkaran  : " + keliling);
           System.out.println("----------------------------------------------------");
         }
    
}
