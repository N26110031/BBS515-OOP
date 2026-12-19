package teniskulubu;

import java.util.Scanner;

import java.util.InputMismatchException;

public class Main {

	public static void main(String[] args) {
		
		Kort kort1 = new Kort (1, "Kapalı Kort 1" , "Kapalı");
		Kort kort2 = new Kort (2, "Kapalı Kort 2" , "Kapalı");
		Kort kort3 = new Kort (3, "Açık Kort 1" , "Açık");
		Kort kort4 = new Kort (4, "Açık Kort 2" , "Açık");
		
		Kort[] kortlar = {kort1, kort2, kort3, kort4};
		
		TenisKulubu kulup = new TenisKulubu();
		
		TenisOkuluRezervasyonu cumartesiTenisOkulu = new TenisOkuluRezervasyonu (kort1, "Cumartesi", "09:30");
		TenisOkuluRezervasyonu pazarTenisOkulu = new TenisOkuluRezervasyonu (kort1, "Pazar", "09:30");
		
		kulup.rezervasyonEkle (cumartesiTenisOkulu);
		kulup.rezervasyonEkle (pazarTenisOkulu);
		
	
	Scanner scanner = new Scanner (System.in);
	
	int secim = -1;
	
	do {

	    try {
		
		System.out.println ("TENİS KULÜBÜ REZERVASYON SİSTEMİ");
		System.out.println ("1 - Kortları Listele");
		System.out.println ("2 - Kort müsaitliğini kontrol et");
		System.out.println ("3 - Müşteri Rezervasyonunu Yap");
		System.out.println ("4 - Antrenör Rezervasyonu Yap");
		System.out.println ("5 - Rezervasyonları Listele");
		System.out.println ("6 - Rezervasyonunu İptal Et");
		System.out.println ("7 - Rezervasyon Güncelle");
		System.out.println ("0 - Programdan Çık");
		System.out.println ("Seçiminiz: ");
		
		secim = scanner.nextInt();
		scanner.nextLine();
		
		switch (secim) {
		
		case 1:
		
		 for (int i = 0; i < kortlar.length; i++) {

		        System.out.println("Kort Adı: " + kortlar[i].getKortAdi());

		        System.out.println("Kort Numarası: " + kortlar[i].getKortNo());

		        System.out.println("Kort Türü: " + kortlar[i].getKortTuru());

		        System.out.println("Kiralama Ücreti: " + Kort.getKiralamaUcreti() + " TL");

		        System.out.println("Rezervasyon Süresi: " + Kort.getRezervasyonSuresi() + " dakika");

		        System.out.println();
		    }
		
		 	break;
		 	
		case 2: {

		    System.out.print("Kort numarasını giriniz (1-4): ");
		    int kortNo = scanner.nextInt();
		    scanner.nextLine();

		    if (kortNo < 1 || kortNo > kortlar.length) {

		        System.out.println("Geçersiz kort numarası.");

		    } else {

		        Kort secilenKort = kortlar[kortNo - 1];

		        System.out.print("Günü giriniz: ");
		        String gun = scanner.nextLine();

		        System.out.print("Saati giriniz: ");
		        String saat = scanner.nextLine();

		        if (kulup.musaitMi(secilenKort, gun, saat)) {
		            System.out.println("Seçilen kort müsaittir.");
		            
		        } else {
		        	
		            System.out.println("Seçilen kort bu gün ve saatte doludur.");
		        }
		    }

		    break;
		}
		
		case 3: {

		    System.out.print("Adınızı giriniz: ");
		    String musteriAdi = scanner.nextLine();

		    System.out.print("Kort numarasını giriniz (1-4): ");
		    int kortNo = scanner.nextInt();
		    scanner.nextLine();

		    if (kortNo < 1 || kortNo > kortlar.length) {

		        System.out.println("Geçersiz kort numarası.");

		    } else {

		        Kort secilenKort = kortlar[kortNo - 1];

		        System.out.print("Günü giriniz: ");
		        String gun = scanner.nextLine();

		        System.out.print("Saati giriniz: ");
		        String saat = scanner.nextLine();

		        MusteriRezervasyonu yeniRezervasyon = new MusteriRezervasyonu( secilenKort, gun, saat, musteriAdi);

		        boolean eklendi =  kulup.rezervasyonEkle(yeniRezervasyon);

		        if (eklendi) {

		            System.out.println("Rezervasyon başarıyla oluşturuldu.");
		            System.out.println("Ödenecek ücret: " + yeniRezervasyon.getUcret() + " TL");

		        } else {

		            System.out.println(
		                    "Bu kort seçilen gün ve saatte doludur.");
		        }
		    }

		    break;
		}
		
		case 4: {

		    System.out.print("Antrenörün adını giriniz: ");
		    String antrenorAdi = scanner.nextLine();

		    System.out.print("Kort numarasını giriniz (1-4): ");
		    int kortNo = scanner.nextInt();
		    scanner.nextLine();

		    if (kortNo < 1 || kortNo > kortlar.length) {

		        System.out.println("Geçersiz kort numarası.");

		    } else {

		        Kort secilenKort = kortlar[kortNo - 1];

		        System.out.print("Günü giriniz: ");
		        String gun = scanner.nextLine();

		        System.out.print("Saati giriniz: ");
		        String saat = scanner.nextLine();

		        AntrenorRezervasyon yeniRezervasyon = new AntrenorRezervasyon( secilenKort, gun, saat, antrenorAdi);

		        boolean eklendi =
		                kulup.rezervasyonEkle(yeniRezervasyon);

		        if (eklendi) {

		            System.out.println( "Antrenör rezervasyonu başarıyla oluşturuldu.");

		            System.out.println( "Antrenör rezervasyonlarından ücret alınmaz.");

		        } else {

		            System.out.println( "Bu kort seçilen gün ve saatte doludur.");
		        }
		    }

		    break;
		}
		
		 	
		case 5:
			kulup.rezervasyonlariListele();
			break;
			
		
		case 6: {

		    System.out.println("MEVCUT REZERVASYONLAR");
		    kulup.rezervasyonlariListele();

		    System.out.print( "İptal edilecek rezervasyon numarasını giriniz: ");

		    int rezervasyonNo = scanner.nextInt();
		    scanner.nextLine();

		    boolean iptalEdildi = kulup.rezervasyonIptal(rezervasyonNo);

		    if (iptalEdildi) {
		        System.out.println("Rezervasyon başarıyla iptal edildi.");
		        
		    } else {
		        System.out.println( "Bu numaraya ait rezervasyon bulunamadı.");
		    }
		    
		    break;
		}
		
		case 7: {

		    System.out.println("MEVCUT REZERVASYONLAR");
		    kulup.rezervasyonlariListele();

		    System.out.print( "Güncellenecek rezervasyon numarasını giriniz: ");

		    int rezervasyonNo = scanner.nextInt();
		    scanner.nextLine();

		    System.out.print("Yeni günü giriniz: ");
		    String yeniGun = scanner.nextLine();

		    System.out.print("Yeni saati giriniz: ");
		    String yeniSaat = scanner.nextLine();

		    String sonuc = kulup.rezervasyonGuncelle(rezervasyonNo, yeniGun, yeniSaat);

		    System.out.println(sonuc);

		    break;
		}
			
		case 0:
			System.out.println ("program kapatıldı.");
			break;
			
			default:
				System.out.println ("Geçersiz Seçim");
			 
		}
		
	    } catch (InputMismatchException hata) {

	        System.out.println( "Hatalı giriş! Lütfen sayı giriniz.");

	        scanner.nextLine();
	    }
		
		System.out.println ();
		
		} while (secim != 0);
	
		scanner.close();
			
	}
}

