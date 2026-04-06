package driver;

import java.util.List;

import org.hibernate.jpa.boot.internal.PersistenceXmlParser;

import Entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
public class Driverr {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("karthikeya");
		System.out.println(emf);
		EntityManager manager=emf.createEntityManager();
		System.out.println("emf created");
		EntityTransaction transaction=manager.getTransaction();
		System.out.println("transaction created");
		Teacher teacher=new Teacher();
//		teacher.setId(104);
//		teacher.setName("madhu");
//		teacher.setAge(25);
//		// transaction begin;
//		transaction.begin();
//	    manager.persist(teacher);
//	    transaction.commit();
//		Teacher teacher1 = manager.find(Teacher.class, 101);
//		if(teacher1!=null)
//		{
//			System.out.println(teacher1.getName());
//		}else {
//			System.out.println("invalid iddd");
//		}
//		transaction.begin();
//		Teacher teacher2 = manager.find(Teacher.class, 103);
//		if(teacher2!=null)
//		{
//			teacher2.setName("maari1115x");
//			teacher2.setAge(26);
//			manager.merge(teacher2);
//			transaction.commit();
//			
//		}
//		else {
//			System.out.println("invalid data");
//		}
////		transaction.begin();
////		Teacher teacher3 = manager.find(Teacher.class, 101);
////		if(teacher3!=null){
////			teacher3.setId(101);
////			manager.remove(teacher3);
////			transaction.commit();
////		}
		
		
	}

}
