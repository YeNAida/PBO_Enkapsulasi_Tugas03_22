public class Mobil {

    private String merk = "Toyota";//read only jika merk diberikan value 
    private int kecepatan; // write only jika kecepatan tidak diberikan value

    public void setMerek(String merk){ // setter untuk merek
        this.merk =merk; // this.merk mengacu pada atribut kelas, merk mengacu pada parameter metode
    
    }

    public String getMerek(){ // getter untuk merek
        return merk; // mengembalikan nilai atribut merk
    }

    public void setKecepatan(int kecepatan){ //setter untuk kecepatan
        this.kecepatan = kecepatan; // this.kecepatan mengacu pada atribut kelas, kecepatan mengacu pada parameter metode
    }
    
    public int getKecepatan(int kecepatan){ // getter untuk kecepatan
        return kecepatan; // mengembalikan nilai atribut kecepatan
    }
    
    public void tampilInfo(){ // method untuk menampilkan info mobil
        System.out.println("Merek Mobil: " + merk); // menampilkan merek mobil
        System.out.println("Kecepatan Mobil: " + kecepatan + " km/h"); // menampilkan kecepatan mobil
    }

}