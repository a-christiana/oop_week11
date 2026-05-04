 class Mobil extends Kendaraan{
    String bagian;;

    Mobil(String nama, int kecepatan, String bagian){
        super(nama, kecepatan);
        this.bagian = bagian;
    }

    @Override
    void bergerak(){
        System.out.println(nama + " digunakan untuk keperluan " + bagian + " dengan kecepatan " + kecepatan + "km/jam");
    }

    @Override
    void showInfo(){
        System.out.println("Mobil Operasional: " + nama + ", bagian: " + bagian);
    }
 }