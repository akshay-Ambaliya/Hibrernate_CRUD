package crud_using_jpql_queries;

import crud_using_inbuilt_methods.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class insertEmployee {
	public static void main(String[] args) {
		EntityManager manager =Persistence.createEntityManagerFactory("persistenceUnitName").createEntityManager();
		EntityTransaction tx = manager.getTransaction();
		
		Employee employee = new Employee(1,"Aryan",75000);
		
		tx.begin();
		
		manager.persist(employee);
		System.out.println("Employee Saved named "+employee.getName());
		
		tx.commit();
		
		//NOTE : JPQL is not supported by insert Queries 
		
	}
}
