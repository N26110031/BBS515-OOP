package teniskulubu;

import java.util.ArrayList;

public class TenisKulubu {
	
	private ArrayList<Rezervasyon> rezervasyonlar;
	
	public TenisKulubu() {
        rezervasyonlar = new ArrayList<>();

	}
	
	public boolean musaitMi(Kort kort, String gun, String saat) {
		
		  for (Rezervasyon rezervasyon : rezervasyonlar) {
			  
			  if (rezervasyon.getKort().getKortNo() == kort.getKortNo() && rezervasyon.getGun().equals(gun) && rezervasyon.getSaat().equals(saat)) {

		         return false;
		  }
	 }
			  return true;
			  
	  }
	
	public boolean rezervasyonEkle (Rezervasyon rezervasyon) {
		
		if (musaitMi(rezervasyon.getKort(), rezervasyon.getGun(), rezervasyon.getSaat())) {
			
			rezervasyonlar.add(rezervasyon);
			return true;
		}
		
		return false;
		
	}
	
	public void rezervasyonlariListele() {
		
		if (rezervasyonlar.size() == 0) {
			System.out.println ("Henüz rezervasyon bulunmamaktadır.");
			return;
		}
		
		for (Rezervasyon rezervasyon : rezervasyonlar) {
			
			System.out.println ("Rezervasyon no: " + rezervasyon.getRezervasyonNo());
			
			System.out.println ("Rezervasyon Türü: " + rezervasyon.getRezervasyonTuru());
			
			System.out.println ("Rzervasyon yapan: " + rezervasyon.getRezervasyonYapan());
			
			System.out.println ("Kort: " + rezervasyon.getKort ().getKortAdi());
			
			System.out.println ("Gün: " + rezervasyon.getGun());
			
			System.out.println ("Saat: " + rezervasyon.getSaat());
			
			System.out.println ("Ücret: " + rezervasyon. getUcret() + "TL");
			
			System.out.println ();
		
			
		}
	}
	
	public boolean rezervasyonIptal (int rezervasyonNo) {
		
		for (int i = 0; i < rezervasyonlar.size(); i++) {
			
			if (rezervasyonlar.get(i).getRezervasyonNo() == rezervasyonNo) {
				
				rezervasyonlar.remove(i);
				return true;
			}
		}
		
		return false;
	}
	
	public String rezervasyonGuncelle( int rezervasyonNo, String yeniGun, String yeniSaat) {

	    for (Rezervasyon guncellenecek : rezervasyonlar) {

	        if (guncellenecek.getRezervasyonNo() == rezervasyonNo) {

	            for (Rezervasyon rezervasyon : rezervasyonlar) {

	                if (rezervasyon.getRezervasyonNo() != rezervasyonNo && rezervasyon.getKort().getKortNo() == guncellenecek.getKort().getKortNo()&& rezervasyon.getGun().equals(yeniGun)  && rezervasyon.getSaat().equals(yeniSaat)) {

	                    return "Seçilen yeni gün ve saatte kort doludur.";
	                }
	            }

	            guncellenecek.setGun(yeniGun);
	            guncellenecek.setSaat(yeniSaat);

	            return "Rezervasyon başarıyla güncellendi.";
	        }
	    }

	    return "Bu numaraya ait rezervasyon bulunamadı.";
	}
}