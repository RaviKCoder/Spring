package com.example.demo;

public class Book {
	String title;
	String author;
	
	public void setTitle(String title) {
		this.title = title;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	
	public void displayBookInfo() {
		System.out.println("Book title: "+title);
		System.out.println("Book author: "+author);
	}
	
}
