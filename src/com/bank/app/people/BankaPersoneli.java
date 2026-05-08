package com.bank.app.people;
import java.util.ArrayList;
import java.util.Random;

public class BankaPersoneli extends Kisi{ // kisiden miras aldım .
	private String personelID;
	private ArrayList <Musteri> musteriler;
	public BankaPersoneli(String ad ,String soyad,String email,int telefonmumarasi) {
		super(ad ,soyad,email,telefonmumarasi); // super kullanarak superclassa eriştim.
		// asağıda 4 haneli random ıd oluşturdum.
		this.personelID = String.valueOf(new Random().nextInt(9000) + 1000); 
		this.musteriler = new ArrayList<>();
	}
	 // override oluşturdum.
    public String toString() {
        return "Personel ID: " + personelID + "  " + getAd() + " " + getSoyad();
    }
	public String getpersonelID() {
		return personelID;
	}
	public ArrayList <Musteri> getmusteriler(){
		return musteriler;
	}
}