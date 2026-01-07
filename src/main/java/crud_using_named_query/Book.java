package crud_using_named_query;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;

@Entity
@NamedQuery(
			name="Book.displayAllBook",
			query = "select b from Book b"
		)
@NamedQuery(
			name="Book.displayBookById",
			query = "select b from Book b where b.bookId=?1"
		)
@NamedQuery(
			name="Book.deleteBookById",
			query = "delete from Book b where b.bookId=?1"
		)
@NamedQuery(
		name="Book.updateBook",
		query = "update Book  b set b.name = ?1, b.price=?2 where b.bookId=?3"
	)
public class Book {
	
	@Id
	private long bookId;
	private String name;
	private int price;
	public long getBookId() {
		return bookId;
	}
	public void setBookId(long bookId) {
		this.bookId = bookId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}	
	
	@Override
	public String toString() {
		return "bookId=" + bookId + ", name=" + name + ", price=" + price;
	}
	
	public Book() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Book(long bookId, String name, int price) {
		super();
		this.bookId = bookId;
		this.name = name;
		this.price = price;
	}

}
