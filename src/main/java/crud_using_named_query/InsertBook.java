package crud_using_named_query;

import crud_using_jpql_queries.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class InsertBook {
	public static void main(String[] args) {
		
		EntityManager manager =Persistence.createEntityManagerFactory("persistenceUnitName").createEntityManager();
		EntityTransaction tx = manager.getTransaction();
		
		Book book = new Book(101,"Akshay",400);
		
		tx.begin();
		manager.persist(book);
		tx.commit();
	}
}
