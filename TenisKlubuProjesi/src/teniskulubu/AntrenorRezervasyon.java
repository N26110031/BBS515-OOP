package teniskulubu;

public class AntrenorRezervasyon extends Rezervasyon {
	
	public AntrenorRezervasyon (Kort kort, String gun, String saat, String rezervasyonYapan) {
		
		super (kort, gun, saat,rezervasyonYapan);
	}
	
	@Override 
	public double getUcret () {
		return 0;
	}
	
	@Override
	public String getRezervasyonTuru() {
		return "Antrenor Rezervasyonu";
	}

}
