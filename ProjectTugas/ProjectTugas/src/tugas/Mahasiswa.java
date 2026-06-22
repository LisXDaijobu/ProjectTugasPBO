package tugas;

public class Mahasiswa {

    // Atribut
    private String nim;
    private String nama;
    private String prodi;

    // Constructor 1 (Default)
    public Mahasiswa() {
        nim = "";
        nama = "";
        prodi = "";
    }

    // Constructor 2 (2 parameter)
    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.prodi = "";
    }

    // Constructor 3 (3 parameter)
    public Mahasiswa(String nim, String nama, String prodi) {
        this.nim = nim;
        this.nama = nama;
        this.prodi = prodi;
    }

    // Method tanpa nilai balik
    public void tampilData() {
        System.out.println("NIM   : " + nim);
        System.out.println("Nama  : " + nama);
        System.out.println("Prodi : " + prodi);
        System.out.println("---------------------");
    }

    // Method dengan nilai balik
    public String getNama() {
        return nama;
    }

    // CREATE
    public String create() {
        return "INSERT INTO mahasiswa (nim, nama, prodi) VALUES ('"
                + nim + "','" + nama + "','" + prodi + "')";
    }

    // READ
    public String read() {
        return "SELECT * FROM mahasiswa";
    }

    // UPDATE
    public String update() {
        return "UPDATE mahasiswa SET nama='" + nama
                + "', prodi='" + prodi
                + "' WHERE nim='" + nim + "'";
    }

    // DELETE
    public String delete() {
        return "DELETE FROM mahasiswa WHERE nim='" + nim + "'";
    }
}
