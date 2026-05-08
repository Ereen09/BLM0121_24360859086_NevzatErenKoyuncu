package com.bank.app.accounts;
import java.util.Random;

public abstract class BankaHesabi {// hayalet boş banka hesabi oluşmasın diye abstract kullandım yoksa sistemde açık oluşur
    private String iban;
    private double bakiye;

    public BankaHesabi(double bakiye) {
        this.iban = "TR" + (new Random().nextInt(90000000) + 10000000);// random iban numarası oluşturdum
        this.bakiye = bakiye;
    }

    public abstract String toString();
// setter getter metodları oluşturdum
    public String getIban() {
    	return iban; 
    	}
    public double getBakiye() {
    return bakiye;
    }
    public void setBakiye(double bakiye) { 
    	this.bakiye = bakiye;
    	}
}
