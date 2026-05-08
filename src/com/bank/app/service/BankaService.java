package com.bank.app.service;

import com.bank.app.people.BankaPersoneli;// banka perosneli ile müşteriye erişmek için import kullandım
import com.bank.app.people.Musteri;
import java.util.ArrayList;

public class BankaService {
    private ArrayList<BankaPersoneli> personeller = new ArrayList<>(); //personel listesi oluşturdum (kapsülleme)yaptım

    
    public void hizmeteBasla(BankaPersoneli p, Musteri m) {//personeli müsteriye bağlayan hizmet aracı metodu
        if (!personeller.contains(p)) personeller.add(p);// contain(içermeyle)fonksiyonuyla kontrol ettim tekrar etmiyorsa listeye ekledim.
        p.getmusteriler().add(m);
        System.out.println("servis " + m.getAd() + " adlı müşteri " + p.getAd() + " adlı personele bağlandı.");
    }
}
