 class SepedaListrik extends Kendaraan{
    int daya;

    SepedaListrik(String nama, int kecepatan, int daya){
        super(nama, kecepatan);
        this.daya = daya;
    }

    @Override
    void bergerak(){
        System.out.println(nama + " bergerak dengan tenaga listrik, kecepatan " + kecepatan + "km/jam");
    }

    @Override
    void showInfo(){
        System.out.println("Sepeda Listrik: " + nama + ", daya: " + daya +"%");
    }
 }