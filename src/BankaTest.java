public class BankaTest {
    public static void main(String[] args) {
        BankaHesabi bireysel = new BankaHesabi("12345", 5000, 3000);

        KurumsalHesap kurumsal = new KurumsalHesap("98765", 10000, 7000, 150);

        try {
            System.out.println("=== Normal Transfer ===");
            bireysel.paraTransferEt(1000);

            System.out.println("\n=== Günlük Limit Aşımı ===");
            bireysel.paraTransferEt(2500);
        }catch (TransferException e) {
            System.out.println("Hata: " + e.getMessage());
        }finally {
            System.out.println("Bireysel hesap işlemi tamamlandı.\n");
        }

        try {
            System.out.println("=== Kurumsal Hesap Transferi ===");
            kurumsal.paraTransferEt(3000);
        }catch (TransferException e) {
            System.out.println("Hata:" + e.getMessage());
        }finally {
            System.out.println("Kurumsal hesap işlemi tamamlandı.");
        }
    }
}
