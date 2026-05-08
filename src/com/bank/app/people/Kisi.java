package com.bank.app.people;

public abstract class Kisi {//abstract kullandım hayalet kisi yani bos hesap oluşturmayı engelledim)
    private String ad;
    private String soyad;  //Uml diyagramlarına göre tanımladım
    private String email;
    private int telefonNumarasi;

    public Kisi(String ad, String soyad, String email, int telefonNumarasi) {
        this.ad = ad;
        this.soyad = soyad;  //constructor oluşturdum
        this.email = email;
        this.telefonNumarasi = telefonNumarasi;
    }

    public abstract String toString();//Burada da aynı neden den dolayı kullandım abstractı

    // Getter ve setter  methodları olusturdum (UML diyagramındaki değişken isimlerine göre)
    public String getAd() {
     return ad; 
     }
    public void setAd(String ad) {
    	this.ad = ad; 
    	}
    public String getSoyad() 
    {
    	return soyad;
    	}
    public void setSoyad(String soyad)
    { 
    	this.soyad = soyad; 
    	}
    public String getEmail() 
    { 
    	return email;
    }
    public void setEmail(String email) { 
    	this.email = email;
    	}
    public long getTelefonNumarasi() {
    	return telefonNumarasi; 
    	}
    public void setTelefonNumarasi(int telefonNumarasi) {
    	this.telefonNumarasi = telefonNumarasi; 
    	}
}
