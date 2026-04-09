package entities;

public class Book {
	
	private String title;
	private String author;
	private Short yearPublished;
	private Double price;
	private Integer quantity;
	
	public Book(String title, String author, short yearPublished, double price, int quantity) {
		this.title = title;
		this.author = author;
		this.yearPublished = yearPublished;
		this.price = price;
		this.quantity = quantity;
	}
	
	
	public String getTitle() {
		return title;
	}
	
	public String getAuthor() {
		return author;
	}
	
	public Short getYearPublished() {
		return yearPublished;
	}
	
	public Double getPrice() {
		return price;
	}
	
	public Integer getQuantity() {
		return quantity;
	}


	@Override
	public String toString() {
		return 	"||Book title:" + title + 
				"|| Author:" + author + 
				"|| Year Published:" + yearPublished + 
				"|| Price = $" + price + " Dollars" +
				"|| Quantity = " + quantity + " units";
	}
	
	public void discount(double percentage) {
		price = price * (1 - percentage/100);
	}
	
}
