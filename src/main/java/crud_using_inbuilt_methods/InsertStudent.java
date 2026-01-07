package crud_using_inbuilt_methods;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class InsertStudent {
	public static void main(String[] args) {
		EntityManager manager =Persistence.createEntityManagerFactory("persistenceUnitName").createEntityManager();
		EntityTransaction tx = manager.getTransaction();
		
		Student student = new Student(2,"khushi",75);
		
		tx.begin();
		
		manager.persist(student);
		System.out.println("Student Saved With Student ID : "+student.getStudId());
		
		tx.commit();
	}
}
