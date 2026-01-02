public class BankaHesabi {
    protected String hesapNo;
    protected double bakiye;
    protected double gunlukLimit;
    protected double gunlukToplamTransfer;

    public BankaHesabi(String hesapNo, double bakiye, double gunlukLimit) {
        this.hesapNo = hesapNo;
        this.bakiye = bakiye;
        this.gunlukLimit = gunlukLimit;
        this.gunlukToplamTransfer = 0;
    }

    public void paraTransferEt(double tutar) throws TransferException {
        if (tutar <= 0) {
            throw new TransferException("Transfer tutarı geçersiz.");
        }

        if (tutar > bakiye) {
            throw new TransferException("Yetersiz bakiye.");
        }

        if (gunlukToplamTransfer + tutar > gunlukLimit) {
            throw new TransferException("Günlük transfer limiti aşıldı.");
        }

        bakiye -= tutar;
        gunlukToplamTransfer += tutar;

        System.out.println("Transfer başarılı. Kalan bakiye: " + bakiye);
    }
}
