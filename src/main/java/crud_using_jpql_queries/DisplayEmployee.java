package crud_using_jpql_queries;

import crud_using_inbuilt_methods.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class DisplayEmployee {
	public static void main(String[] args) {
		EntityManager manager =Persistence.createEntityManagerFactory("persistenceUnitName").createEntityManager();
		
		Query query = manager.createQuery("from Employee e where e.empId=?1");
		query.setParameter(1, 1);
		
		// OR we can use Named Parameter
		/*
		 * 	Query query = manager.createQuery("from Employee e where e.empId=:empid");
		 * 	query.setParameter("empid", 1);
		 * 
		 */
		 
		Employee emp = (Employee)query.getSingleResult();
		
		System.out.println(emp);
	}
}
