package learngautomation;

import java.util.Objects;

public class Book {
	private final String isbn;
	private final String title;
	private boolean borrowed;
	public Book(String isbn,String title) {
		this.isbn=Objects.requireNonNull(isbn);
		this.title=Objects.requireNonNull(title);
		this.borrowed=false;  }
	public String getIsbn() { return isbn; }
	public String getTitle() { return title; }
	public boolean isBorrowed() { return borrowed; }
	
	void markBorrowed() { this.borrowed=true; }
	void markReturned() { this.borrowed=false; }

}
