package com.blc;

public class Library {

	int bookID;
	String author;
	String tittle;
	double price;
	int pages;
	
	void setbookdetails(int id,String name,String cover,double cost, int count) {
		bookID = id;
		author = name;
		tittle = cover;
		price = cost;
		pages = count;
	}
	void displayBookDetails() {
		System.out.println(" BookID :  "+bookID);
		System.out.println(" Name   :  "+author);
		System.out.println(" Tittle :  "+tittle);
		System.out.println(" Cost   :  "+price);
		System.out.println(" Pages  :  "+pages);
	}
}
