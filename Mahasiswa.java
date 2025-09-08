public class Mahasiswa {
    private String nama = "Toyota";//read only
    private String nim;

    public void setNama(String nama){
        this.nama = nama;
    
    }

    public String getNama(){
        return nama;
    }

    public void setNim(String nim){
        this.nim = nim;
    }
    
    public String getNim(){
        return nim;
    }
}
