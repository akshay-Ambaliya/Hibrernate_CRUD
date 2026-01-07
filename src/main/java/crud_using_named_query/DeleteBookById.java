package crud_using_named_query;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class DeleteBookById {
	public static void main(String[] args) {
		EntityManager manager =Persistence.createEntityManagerFactory("persistenceUnitName").createEntityManager();
		EntityTransaction tx = manager.getTransaction();
		
		
		Query query = manager.createNamedQuery("Book.deleteBookById");
		query.setParameter(1, 101);
		
		tx.begin();
		
		query.executeUpdate();
		
		tx.commit();
		
		System.out.println("Book Deleted : ");
	}
}
