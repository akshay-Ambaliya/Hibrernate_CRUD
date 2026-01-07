package crud_using_jpql_queries;

import java.util.List;

import crud_using_inbuilt_methods.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class DisplayAllEmployee {
	public static void main(String[] args) {
		
		EntityManager manager =Persistence.createEntityManagerFactory("persistenceUnitName").createEntityManager();
		
		Query query = manager.createQuery("from Employee e");
		
		List<Employee> employees = query.getResultList();
		
		for(Employee emp : employees) {
			System.out.println(emp);
		}
		
	}
}
