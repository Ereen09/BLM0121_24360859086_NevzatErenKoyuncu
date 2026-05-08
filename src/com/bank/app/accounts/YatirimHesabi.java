package com.bank.app.accounts;

public class YatirimHesabi extends BankaHesabi { //banka hesabini miras alıyor
    private String hesapTuru = "Yatirim Hesabi";

    public YatirimHesabi(double bakiye) {
        super(bakiye);// super kullandım ata sınıftaki bakiye değişkenine erişmek için
    }

    public void paraEkle(double miktar) { //bakiyeme para ekleme
        setBakiye(getBakiye() + miktar);
    }

    public void paraCek(double miktar) {
        if (getBakiye()>=miktar) { //cekilecek miktarın bakiyeden az olup olmadığını kontrol ettim
            setBakiye(getBakiye()-miktar);
        }
    }

    //override oluştu hesap turunu ibanı ve bakiyeyi döndürüyor 
    public String toString() {
        return hesapTuru + " İban: " + getIban() + " bakiye: " + getBakiye();
    }
}
