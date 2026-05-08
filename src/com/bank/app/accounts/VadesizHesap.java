package com.bank.app.accounts;
import com.bank.app.cards.KrediKarti; // Kredi kartı paketine erişmek için kullandım

public class VadesizHesap extends BankaHesabi {
    private String hesapTuru = "Vadesiz Hesap";

    public VadesizHesap(double bakiye) {
        super(bakiye);//ata sınıftaki değişkene erişmek için kullandım
    }

    public void paraTransferi(BankaHesabi aliciHesap, BankaHesabi gonderenHesap, double miktar) {
        if (gonderenHesap.getBakiye() >= miktar) {
            // Gönderen hesaptan parayı düş
            gonderenHesap.setBakiye(gonderenHesap.getBakiye() - miktar);
            
            // DOĞRU SATIR: Alıcının mevcut bakiyesine ekle
            aliciHesap.setBakiye(aliciHesap.getBakiye() + miktar); 
        }
    }

    public void krediKartıBorcOdeme(KrediKarti kart,double miktar) {
    	if(this.getBakiye()>= miktar){  // kredi kartı borcu ödemek için bakiye kontrolü yaptım
    		this.setBakiye(this.getBakiye()-miktar);    
    		kart.setGuncelBorc(kart.getGuncelBorc() - miktar);  // guncelborcubuldum
    	}
    }

    //override oluştu
    public String toString() {
        return hesapTuru+ "İban:"+getIban()+ "bakiye:"+getBakiye();
    }
}
