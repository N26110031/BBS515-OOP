package teniskulubu;

public abstract class Rezervasyon {
	
	private static int sonrakiRezervasyonNo = 1;
	
	private int rezervasyonNo;
	private Kort kort;
	private String gun;
	private String saat;
	private String rezervasyonYapan;
	
	public Rezervasyon (Kort kort, String gun, String saat, String rezervasyonYapan) {
		
		this.rezervasyonNo = sonrakiRezervasyonNo;
		sonrakiRezervasyonNo++;
		
		this.kort = kort;
		this.gun = gun;
		this.saat = saat;
		this.rezervasyonYapan = rezervasyonYapan;
	
	}
		
		public int getRezervasyonNo() {
			return rezervasyonNo;
		}
		
		public Kort getKort () {
			return kort;
		}
		
		public String getGun() {
			return gun;
		}
		
		public String getSaat () {
			return saat;
		}
		
		public void setGun(String gun) {
		    this.gun = gun;
		}

		public void setSaat(String saat) {
		    this.saat = saat;
		}
		
		public String getRezervasyonYapan () {
			return rezervasyonYapan;
		}
		
		public abstract double getUcret();
		
		public abstract String getRezervasyonTuru();
		
	}
	

