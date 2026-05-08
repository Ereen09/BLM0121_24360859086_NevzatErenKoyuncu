package com.bank.app.people;

import com.bank.app.accounts.BankaHesabi; // diğer paketlere erişmek için import kullandım.
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;
import java.util.ArrayList;
import java.util.Random;

public class Musteri extends Kisi { 
    private String musteriNumarasi;
    private ArrayList<BankaHesabi>hesaplar;
    private ArrayList<KrediKarti> krediKartlari;

    public Musteri(String ad, String soyad, String email, int telefonNumarasi) { //constructor olusturdum
        super(ad, soyad, email, telefonNumarasi);// ata class kisye eriştim
        this.musteriNumarasi = String.valueOf(new Random().nextInt(900000)+1000); //& haneli random müsteri nosu oluşturdum
        this.hesaplar = new ArrayList<>();
        this.krediKartlari = new ArrayList<>();
    }

    public void hesapEkle(String hesapTuru, double bakiye) {
        if (hesapTuru.equals("Vadesiz")) {// vadesiz hesap mı olduğunu kontrol ettim
            hesaplar.add(new VadesizHesap(bakiye));//vadesiz hesap oluşturdum
        } else if (hesapTuru.equals("Yatirim")) { // vadesiz hesap değilse yatırım hesabı olusturdum
            hesaplar.add(new YatirimHesabi(bakiye));
        }
    }

    public void krediKartiEkle(double limit) {
        // Kart borcu başlangıçta 0 atadım
        krediKartlari.add(new KrediKarti(limit,0));
    }

    public void hesapSil(BankaHesabi hesap) {
        // Bakiyenin 0 olup olmadığını kontrol ediyorum
        if (hesap.getBakiye() == 0) {
            hesaplar.remove(hesap); // Listeden hesabı  silmek için remove kullandım
            System.out.println(" hesap silindi.");
        } else {
            System.out.println(" Bakiyede para var silemezsin");
        }
    }

    public void krediKartiSil(KrediKarti kart) {
        if (kart.getGuncelBorc() > 0) { // borc kontrolü yaptım
            System.out.println("Lütfen öncelikle borç ödemesi yapınız.");
        } else {
            krediKartlari.remove(kart);
        }
    }

    //overide oluşturdum
    public String toString() {
        return "Müşteri No: " + musteriNumarasi + "  " + getAd() + " " + getSoyad();
    }

    // Getter metodları
    public String getMusteriNumarasi() {
    	return musteriNumarasi;
    	}
    public ArrayList<BankaHesabi> getHesaplar() { 
    	return hesaplar;
    	}
    public ArrayList<KrediKarti> getKrediKartlari() {
    	return krediKartlari;
    	}
}