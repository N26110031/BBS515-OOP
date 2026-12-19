package teniskulubu;

public class TenisOkuluRezervasyonu extends Rezervasyon {
	
	public TenisOkuluRezervasyonu (Kort kort, String gun, String saat) {
		
		super (kort, gun, saat, "Tenis Okulu");
	}
	
	@Override
	public double getUcret () {
		return 0;
	}
	
	@Override
	public String getRezervasyonTuru() {
		return "Tenis Okulu";
	}

}
