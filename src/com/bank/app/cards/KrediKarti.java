package com.bank.app.cards;
import java.util.Random; // random oluşturmak için ekledim 

public class KrediKarti {
    private String kartNumarasi;
    private double limit;
    private double guncelBorc;
    private double kullanilabilirLimit;

    public KrediKarti(double limit, double guncelBorc) {
        
        this.kartNumarasi = String.valueOf(new Random().nextLong(90000000L) + 10000000L);// random 7 haneli kart numarası oluşturdum
        this.limit = limit;
        this.guncelBorc = guncelBorc;
        this.kullanilabilirLimit = limit - guncelBorc;
    }
 // setter ve getter metodları
    public double getGuncelBorc() {
    	return guncelBorc; 
    	}
    public void setGuncelBorc(double guncelBorc) { 
        this.guncelBorc = guncelBorc; 
        this.kullanilabilirLimit= this.limit-this.guncelBorc; // this kullandım belirtmek içi
    }

   // Override oluştu
    public String toString() {
        return "Kart Nosu: " + kartNumarasi + "  Borç: " + guncelBorc;
    }
}
