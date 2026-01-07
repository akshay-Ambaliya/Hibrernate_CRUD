package crud_using_inbuilt_methods;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class DisplayAllStudent {
	public static void main(String[] args) {
		EntityManager manager =Persistence.createEntityManagerFactory("persistenceUnitName").createEntityManager();
		
		Query query = manager.createQuery("from Student s");
		
		List<Student> students = query.getResultList();
		
		for(Student std : students) {
			System.out.println(std);
		}
		
	}
}
