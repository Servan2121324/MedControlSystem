
public class Main {

	public static void main(String[] args) {
		 LungCancerPatient1 lungCancerPatient1  = new LungCancerPatient1();
		 lungCancerPatient1.setHastalikAdi("Akciğer Kanseri  " );
		lungCancerPatient1.sethastalikDüzeyi("Düşük Seviyede  " );
		lungCancerPatient1.setİlacAdı("Parasetamol  ");
		lungCancerPatient1.setTaneMiktari(20);
		lungCancerPatient1.setİlacNo(2934821);
		lungCancerPatient1.setİlacBilesenleri("Povidon ,  Talk , Laktoz");
		 lungCancerPatient1.İlacEtkiDurumu();
		 System.out.println("Hastalik Adı : " + lungCancerPatient1.getHastalikAdi());
		 System.out.println("Hastalik Düzeyi : " + lungCancerPatient1.gethastalikDüzeyi());
		 System.out.println("İlac Adı :  " + lungCancerPatient1.getİlacAdı());
		 System.out.println("Tane Mşktarı : " + lungCancerPatient1.getTaneMiktari());
		 System.out.println("İlac No : " + lungCancerPatient1.getİlacNo());
		 System.out.println("İlac Bileşenleri : " + lungCancerPatient1.getİlacBilesenleri());
		 
		 System.out.println("---------------------------------");
		 
		LungCancerPatient2 lungCancerPatient2 = new LungCancerPatient2();
		lungCancerPatient2.setHastalikAdi("Akciğer Kanseri ");
		 lungCancerPatient2.sethastalikDüzeyi("Orta Seviyede " );
		 lungCancerPatient2.setİlacAdı("Tramadol " );
		 lungCancerPatient2.setTaneMiktari(30);
		 lungCancerPatient2.setİlacNo(2932414);
		lungCancerPatient2.setİlacBilesenleri("Maagnezyum Sterat, Sodyum , Laktoz ");
		 lungCancerPatient2.İlacEtkiDurumu();
		 System.out.println("Hastalik Adi :  " + lungCancerPatient2.getHastalikAdi());
		 System.out.println("Hastalik Düzeyi : " + lungCancerPatient2.gethastalikDüzeyi());
		 System.out.println("İlac Adı  : " + lungCancerPatient2.getİlacAdı() );
		 System.out.println("Tane Miktarı : " + lungCancerPatient2.getTaneMiktari());
		 System.out.println("İlac No : " + lungCancerPatient2.getİlacNo());
		 System.out.println("İlaç Bileşenleri : " + lungCancerPatient2.getİlacBilesenleri());
		 
		 System.out.println("--------------------------------------");
		 
		 

	}

}

	


