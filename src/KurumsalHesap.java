public class KurumsalHesap extends BankaHesabi {
    private double islemUcreti;

    public KurumsalHesap(String hesapNo, double bakiye, double gunlukLimit, double islemUcreti) {
        super(hesapNo, bakiye, gunlukLimit);
        this.islemUcreti = islemUcreti;
    }

    public void paraTransferEt(double tutar) throws TransferException {
        double toplamTutar = tutar + islemUcreti;

        if (toplamTutar > bakiye) {
            throw new TransferException("İşlem ücreti dahil bakiye yetersiz.");
        }

        if (gunlukToplamTransfer + tutar > gunlukLimit) {
            throw new TransferException("Günlük transfer limiti aşıldı.");
        }

        bakiye -= toplamTutar;
        gunlukToplamTransfer += tutar;

        System.out.println("Kurumsal transfer başarılı.");
        System.out.println("İşlem ücreti: " + islemUcreti);
        System.out.println("kalan bakiye: " + bakiye);
    }
}
