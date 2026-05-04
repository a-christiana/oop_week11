public class App {
    public static void main(String[] args) throws Exception {
        
        Kendaraan[] daftar = new Kendaraan[4];

        daftar[0] = new BusKampus("Toyota", 40, 35);
        daftar[1] = new Mobil("Mercedes Benz", 60, "Administrasi");
        daftar[2] = new SepedaListrik("UWinFly", 25, 100);
        
        daftar[3] = new Kendaraan("Ambulance", 80){
            @Override
            void bergerak(){
                System.out.println(nama + " berjalan dalam keadaan darurat dengan kecepatan " + kecepatan + "km/jam");
            }

            @Override
            void showInfo(){
                System.out.println("Ini Kendaraan Darurat");
            }
        };

        for (Kendaraan k : daftar){
            k.showInfo();
            k.bergerak();
            System.out.println();
        }
    }
}