package crud_using_inbuilt_methods;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class UpdateStudent {
	public static void main(String[] args) {
		EntityManager manager =Persistence.createEntityManagerFactory("persistenceUnitName").createEntityManager();
		EntityTransaction tx = manager.getTransaction();
		
		tx.begin();
		
		Student std = manager.find(Student.class,2);
		
		System.out.println("Before Updation : ");
		System.out.println(std);
		
		std.setMarks(88);
		
		manager.merge(std);
		
		System.out.println("After updation : ");
		System.out.println(std);
		
		tx.commit();
	}	
}
