package application;

import java.util.Locale;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

import entities.Book;

public class Program {
	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		List<Book> list = new ArrayList();

		int option;
		String title;
		String author;
		short yearPublished;
		double price;
		int quantity;

		do {
			System.out.println("===== LIBRARY SYSTEM =====");
			System.out.printf(
					  "1. Add book%n"
					+ "2. List all books%n"
					+ "3. Search book by title%n"
					+ "4. Remove book by title%n"
					+ "5. Apply discount to all books%n"
					+ "6. Show most expensive book%n"
					+ "7. Show books out of stock (quantity = 0)%n"
					+ "0. Exit%n");
			
			System.out.println("CHOOSE AN OPTION:");
			option = sc.nextInt();
			sc.nextLine();

			switch (option) {
			case 1:
				System.out.print("Title:"); title = sc.nextLine();
				
				System.out.print("Author:"); author = sc.nextLine();

				System.out.print("Release year:"); yearPublished = sc.nextShort();sc.nextLine();

				System.out.print("Price:"); price = sc.nextDouble();sc.nextLine();

				System.out.print("Quantity:"); quantity = sc.nextInt();sc.nextLine();

				Book book = new Book(title, author, yearPublished, price, quantity);
				list.add(book);
				System.out.println("Book stored!");
				System.out.println("\n\n");
				break;

			case 2:
				if(list.isEmpty())
					System.out.println("NO BOOKS REGISTERED!");
				else {
				for (Book x : list) {
					System.out.println(x + "\n");
					}
				}
				break;

			case 3:
				System.out.print("Which book are you looking for:");
				String bookSearch = sc.nextLine();
				boolean found = false;
				for (Book x : list) {
					if (x.getTitle().equalsIgnoreCase(bookSearch)) {
						System.out.println("Book found!");
						System.out.println(x);
						System.out.println("\n\n");
						found = true;
					}
				}
					if (!found) {
					System.out.println("Book not found!");
					System.out.println("\n\n");
					}
				break;

			case 4:
				System.out.print("Which book are you removing:");
				String bookRemove = sc.nextLine();
				Book toRemove = null;
				for (Book x : list) {
					if (x.getTitle().equalsIgnoreCase(bookRemove)) {
						toRemove = x;
					}
				}

				if (toRemove != null) {
					list.remove(toRemove);
					System.out.println("Book removed!\n\n");
				} else
					System.out.println("Book not found!\n\n");
				break;
				
				
			case 5:
				System.out.print("What is the percentage of the discount:");
				double percentage = sc.nextDouble();
				sc.nextLine();
				
				for(Book x : list) {
					x.discount(percentage);
					System.out.println("Discount applied!");
					System.out.println("Book: " + x.getTitle() + "New price: $" + String.format("%.2f", x.getPrice()));
				}
				
				break;
				
			case 6:
				Double highPrice = 0.0;
				for(Book x : list) {
					if(x.getPrice() > highPrice) 
						highPrice = x.getPrice();
				}
				for(Book x : list) {
					if(x.getPrice().equals(highPrice)) {
						System.out.println("Most expensive book:");
						System.out.println(x);
						}	
					}
				break;
				
			case 7:
				System.out.println("BOOKS OUT OF STOCK\n");
				for(Book x : list) {
					if(x.getQuantity().equals(0)){
						System.out.println(x);
						}
					}
				break;
				
			default:
				System.out.println("Option invalid!");
				break;
				}
			
		} while (option != 0);

		sc.close();
	}

}
