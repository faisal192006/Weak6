import java.util.Scanner;

public class LatihanSwitch {
    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);

        System.out.println("apakah anda manusia : ");
        String confirm = ns.nextLine();

        if (confirm.toLowerCase().equals("ya")) {
            System.out.println("Menu");
            System.out.println("1. persegi");
            System.out.println("2. persegi panjang");
            System.out.println("3. exit");
            System.out.println("masukkan pilihan anda : ");
            int pilihan = ns.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("menghitung luas persegi : ");
                    int sisi, luasPersegi;
                    System.out.println("masukkan sisi : ");
                    sisi = ns.nextInt();

                    luasPersegi = sisi * sisi;

                    if (luasPersegi > 1000 && luasPersegi < 2000) {
                        System.out.println("luas persegi adalah : " + luasPersegi + "besar");
                    } else if (luasPersegi >= 500 & luasPersegi <= 1000) {
                        System.out.println("luas persegi adalah : " + luasPersegi + "sedang");
                    } else if (luasPersegi < 500 && luasPersegi > 0) {
                        System.out.println("luas persegi adalah : " + luasPersegi + "kecil");
                    } else if (luasPersegi < 0) {
                        System.out.println("ukuran tidak valid");
                    } else {
                        System.out.println("luas persegi sangat besar");
                    }

                    break;
                case 2:
                    System.out.println("menghitung luas persegi panjang : ");
                    int panjang, lebar, luasPersegiPanjangP;
                    System.out.println("masukkan panjang : ");
                    panjang = ns.nextInt();
                    System.out.println("masukkan lebar : ");
                    lebar = ns.nextInt();

                    luasPersegiPanjangP = panjang * lebar;
                    System.out.println("luas persegi panjang : " + luasPersegiPanjangP);
                    break;
                case 3:
                    break;
                default:
                    System.out.println("inputan salah");
            }

        } else {
            System.out.println("tidak ada akses");
        }

        ns.close();
    }
}