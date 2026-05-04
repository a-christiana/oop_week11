abstract class Kendaraan{
    String nama;
    int kecepatan;
    
    Kendaraan(String nama, int kecepatan){
    this.nama = nama;
    this.kecepatan = kecepatan;
    }
    
    abstract void bergerak();
    abstract void showInfo();
}

// ini template semua kendaraan, jadi nanti
// semuanya bisa bergerak dan menampilkan info