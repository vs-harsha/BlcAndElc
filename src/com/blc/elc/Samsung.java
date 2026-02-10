package com.blc.elc;

public class Samsung {
	
	String brand;
	String series;
	double displaysize;
	String processer; 
	double cost;
	int ram;
	int storage;
	int battery;
	char countryregion;
	
	void mobileDetails(String b, String s,double d,String p,double c,
	int r,int m, int a, char g) {
		brand = b;
		series = s;
		displaysize = d;
		processer = p; 
		cost = c;
		ram = r;
		storage = m;
		battery = a;
		countryregion = g;
	}
	void printingDetails() {
		System.out.println("MobileCompany     : " + brand);
		System.out.println("Series            : " + series);
		System.out.println("DisplaySize       : " + displaysize);
		System.out.println("ProcesserChip     :" + processer);
		System.out.println("MobilePrice       : " + cost);
		System.out.println("RAM               : " + ram + "GB");
		System.out.println("Storage           : " + storage + "TB");
		System.out.println("BatteryCapacity   : " + battery + " MAH" );
		System.out.println("CountyRegion      : " + countryregion);
	}
}
