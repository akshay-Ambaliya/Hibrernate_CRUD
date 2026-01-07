package crud_using_inbuilt_methods;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class DisplayRecord {
	public static void main(String[] args) {
		EntityManager manager =Persistence.createEntityManagerFactory("persistenceUnitName").createEntityManager();
		
		Student student = manager.find(Student.class, 2);
		
		System.out.println(student.getStudId());
	}
}
