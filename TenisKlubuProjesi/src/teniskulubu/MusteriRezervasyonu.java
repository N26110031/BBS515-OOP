package teniskulubu;

public class MusteriRezervasyonu extends Rezervasyon {
	
	public MusteriRezervasyonu (Kort kort, String gun, String saat, String rezervasyonYapan) {
		
		super (kort, gun, saat,rezervasyonYapan);
	}
	
	@Override
	public double getUcret () {
		return Kort.getKiralamaUcreti ();
	}
	
	@Override
	public String getRezervasyonTuru () {
		return "Musteri Rezervasyonu";
	}

}
