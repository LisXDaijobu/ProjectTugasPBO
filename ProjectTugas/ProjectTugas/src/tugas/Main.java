package tugas;

public class Main {

    public static void main(String[] args) {

        // Object Constructor 1
        Mahasiswa mhs1 = new Mahasiswa();

        // Object Constructor 2
        Mahasiswa mhs2 = new Mahasiswa("23123456", "Budi");

        // Object Constructor 3
        Mahasiswa mhs3 = new Mahasiswa(
                "23123457",
                "Andi",
                "Teknik Informatika"
        );

        // Menampilkan data
        mhs1.tampilData();
        mhs2.tampilData();
        mhs3.tampilData();

        // Method dengan nilai balik
        System.out.println("Nama Mahasiswa : " + mhs3.getNama());

        // Menampilkan SQL CRUD
        System.out.println("\nSQL CREATE");
        System.out.println(mhs3.create());

        System.out.println("\nSQL READ");
        System.out.println(mhs3.read());

        System.out.println("\nSQL UPDATE");
        System.out.println(mhs3.update());

        System.out.println("\nSQL DELETE");
        System.out.println(mhs3.delete());
    }
}
