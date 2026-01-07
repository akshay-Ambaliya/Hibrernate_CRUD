package crud_using_named_query;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class UpdateBook {
	public static void main(String[] args) {
		EntityManager manager =Persistence.createEntityManagerFactory("persistenceUnitName").createEntityManager();
		EntityTransaction tx = manager.getTransaction();
		
		
		Query query = manager.createNamedQuery("Book.updateBook");
		query.setParameter(1, "Parallel Universe");
		query.setParameter(2, 410);
		query.setParameter(3, 101);
		
		tx.begin();
		
		query.executeUpdate();
		
		tx.commit();
		
		System.out.println("Book Updated : ");
	}
}
