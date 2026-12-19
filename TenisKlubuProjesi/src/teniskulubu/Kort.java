package teniskulubu;

public class Kort {
	
	private int kortNo;
	private String kortAdi;
	private String kortTuru;
	
	private static final double KIRALAMA_UCRETI = 1500.0;
	private static final int REZERVASYON_SURESI = 50;
	
	public Kort (int kortNo, String kortAdi,  String kortTuru) {
		
		this.kortNo = kortNo;
		this.kortAdi = kortAdi;
		this.kortTuru = kortTuru; 
	}
	
	public int getKortNo() {
		return kortNo;
	}
	
	public String getKortAdi() {
		return kortAdi;
	}
	
	public String getKortTuru() {
		return kortTuru;
	}
	
	public static double getKiralamaUcreti() {
		return KIRALAMA_UCRETI;
	}
	
	public static int getRezervasyonSuresi() {
		return REZERVASYON_SURESI;
	}

}
