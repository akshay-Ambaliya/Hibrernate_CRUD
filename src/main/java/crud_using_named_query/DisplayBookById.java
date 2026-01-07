package crud_using_named_query;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class DisplayBookById {
	
	public static void main(String[] args) {
		EntityManager manager =Persistence.createEntityManagerFactory("persistenceUnitName").createEntityManager();
		EntityTransaction tx = manager.getTransaction();
		
		
		Query query = manager.createNamedQuery("Book.displayBookById");
		query.setParameter(1, 101);
		
		Book book = (Book)query.getSingleResult();
		
		System.out.println(book);
		
		tx.begin();
	}
}
