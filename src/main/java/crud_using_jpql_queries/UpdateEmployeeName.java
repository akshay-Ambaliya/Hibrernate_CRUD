package crud_using_jpql_queries;

import crud_using_inbuilt_methods.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class UpdateEmployeeName {
	public static void main(String[] args) {
		
		EntityManager manager =Persistence.createEntityManagerFactory("persistenceUnitName").createEntityManager();
		EntityTransaction tx = manager.getTransaction();
		
		tx.begin();
		
		Query query = manager.createQuery("update Employee e set e.name=?1 where e.empId=?2");

		query.setParameter(1, "Akshay");
		query.setParameter(2, 1);
		
		// OR we can use Named Parameter
		/*
		 * 	Query query = manager.createQuery("from Employee e set e.name=:ename where e.empid=:empid ");
		 * 	query.setParameter("ename", "Akshay");
		 * 	query.setParameter("empid", 2);
		 */
		
		query.executeUpdate();
		System.out.println("Employee Updated...");
		
		tx.commit();
		
	}
}
