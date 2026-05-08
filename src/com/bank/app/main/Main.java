package com.bank.app.main;
// import ederek diğer sınıflara eriştim 
import com.bank.app.people.Musteri;
import com.bank.app.people.BankaPersoneli;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.cards.KrediKarti;
import com.bank.app.service.BankaService;

public class Main {
    public static void main(String[] args) {
        // Müsteri ve personeli ürettim
        BankaService servis = new BankaService();
        BankaPersoneli personel = new BankaPersoneli("Salih", "Kaya", "salih@banka.com", 544113);
        Musteri musteri = new Musteri(" Eren", "Koyuncu", "eren@koyuncu.com", 530999);
        servis.hizmeteBasla(personel, musteri);
        //hesap açtım
        musteri.hesapEkle("Vadesiz", 0.0); // birinci hesap
        musteri.hesapEkle("Vadesiz", 0.0); // ikinci hesap     
        VadesizHesap h1 = (VadesizHesap) musteri.getHesaplar().get(0);
        VadesizHesap h2 = (VadesizHesap) musteri.getHesaplar().get(1);

        // para yatırdım
        h1.setBakiye(3000.0);
        System.out.println(" \n Para yatırıldı. ibanı: " + h1.getIban() + " Bakiyesi: " + h1.getBakiye() + " TL");

        // para transferi
        System.out.println("h1 den h2 ye 1200 aktarılıyor");
        h1.paraTransferi(h2,h1, 1200.0);
        System.out.println("H1 bakiyesi: " + h1.getBakiye() + "  H2 Bakiyesi: " + h2.getBakiye());

        // kredi kartı tanımlama yaptım burada
        musteri.krediKartiEkle(5000.0);
        KrediKarti kart = musteri.getKrediKartlari().get(0);
        kart.setGuncelBorc(800.0); // mevcut borc eklendi
        System.out.println("\n Kart tanımlandı. No: " + kart.toString());

        // kredi kartı borcu ödeme 
        System.out.println(" H1 üzerinden 400 TL borç ödenecek");
        h1.krediKartıBorcOdeme(kart, 400.0);
        System.out.println("Kalan Borç: " + kart.getGuncelBorc() + "  hesapta kalan bakiye : " + h1.getBakiye());

        //hesap silme işlemi
  
        System.out.println("\n Hesap 2 silmek amaç");
        musteri.hesapSil(h2); // Bakiye 1200 olduğu için silmeyecek

        System.out.println("Hesap 2 bakiyesi sıfırlanıyor...");
        h2.setBakiye(0.0);
        musteri.hesapSil(h2); // test seneryosu için sıfırlmaktan başka bir fikir gelmedi aklıma sıfırlayıp test ettim

       
        
       
    }
}
