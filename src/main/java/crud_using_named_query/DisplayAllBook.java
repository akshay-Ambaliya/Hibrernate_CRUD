package crud_using_named_query;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class DisplayAllBook {
	public static void main(String[] args) {
		EntityManager manager =Persistence.createEntityManagerFactory("persistenceUnitName").createEntityManager();
		EntityTransaction tx = manager.getTransaction();
		
		
		Query query = manager.createNamedQuery("Book.displayAllBook");
		
		List<Book> books = query.getResultList();
		
		for(Book book:books) {
			System.out.println(book);
		}
		
		tx.begin();
	}
}
