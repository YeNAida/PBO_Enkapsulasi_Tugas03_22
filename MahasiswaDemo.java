public class MahasiswaDemo {
    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa();
        mhs1.setNama("Yola Nur Aida");
        mhs1.setNim("244107060024");

        System.out.println("Nama Mahasiswa: " + mhs1.getNama());
        System.out.println("NIM Mahasiswa: " + mhs1.getNim());

        System.out.println(mhs1.getNama());
        mhs1.setNim("244107060024");

    }
}
