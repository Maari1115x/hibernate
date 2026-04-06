

import java.util.List;

import Entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Driver2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("karthikeya");
		System.out.println(emf);
		EntityManager manager=emf.createEntityManager();
		System.out.println("emf created");
		EntityTransaction transaction=manager.getTransaction();
		System.out.println("transaction created");
		
		Query query=manager.createQuery("select t from  Teacher t where t.age=25");
		
		List<Teacher>result=query.getResultList();
		
		for(Teacher x:result) {
			System.out.println(x.getName());
		}
	}

}

