public class MobilDemo {

    public static void main(String[] args) {
        Mobil mobil1 = new Mobil(); // membuat objek mobil1 dari kelas Mobil
        // mobil1.setMerek("Toyota"); untuk set merek menggunakan setter
        // mobil1.setKecepatan(100); untuk set kecepatan mehnggunakan setter

        mobil1.tampilInfo(); // menampilkan info mobil
        
        // System.out.println("Merek Mobil: " + mobil1.getMerek());
        // System.out.println("Kecepatan Mobil: " + mobil1.getKecepatan(100) + " km/h");

        System.out.println(mobil1.getMerek()); // menampilkan merek mobil
        mobil1.getKecepatan(1000); // menampilkan kecepatan mobil

    }
}