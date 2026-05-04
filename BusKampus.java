 class BusKampus extends Kendaraan{
    int kapasitas;

    BusKampus(String nama, int kecepatan, int kapasitas){
        super(nama, kecepatan);
        this.kapasitas = kapasitas;
    }

    @Override
    void bergerak(){
        System.out.println(nama + " berjalan mengelilingi kampus dengan kecepatan " + kecepatan + "km/jam");
    }

    @Override
    void showInfo(){
        System.out.println("Bus Kampus: " + nama + ", kapasitas: " + kapasitas);
    }
 }