package com.blc.elc;

public class Details {

	public static void main(String[] args) {
		Samsung s = new Samsung();
		Samsung s1 = new Samsung();
		s.mobileDetails("SAMSUNG", "S26 Ultra", 6.01 ," SnapDragon 8 Elte Gen5 ",96000.00, 12 , 1 , 5600, 'I');
		s1.mobileDetails("APPLE", "17 ProMax", 6.09 ," A18 ",95599.00, 12 , 1 , 5000, 'U');
		s.printingDetails();
		System.out.println("++++++++++_____________________+++++++++++");
		
		s1.printingDetails();
	}

}
