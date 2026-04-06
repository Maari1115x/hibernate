package driver;

import java.util.List;

import Entity.School;
import Entity.principal;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class SchoolInstitute {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("karthikeya");
		System.out.println(emf);
		EntityManager manager=emf.createEntityManager();
		System.out.println("emf created");
		EntityTransaction transaction=manager.getTransaction();
		System.out.println("transaction created");
//		School school=new School();
//		school.setSchoolId(1);
//		school.setSchoolName("sree bharatheya vidya bhavan  ");
//		principal principal=new principal();
//		principal.setPid(101);
//		principal.setPname("janardhan");
//		principal.setAge(45);
//		transaction.begin();
//		school.setPrincipal(principal);
//		manager.persist(principal);
//		manager.persist(school);
//		transaction.commit();
		//fetch data from school;
//		Query query=manager.createQuery("from School");
//List<School>schools=query.getResultList();
//		
//		for(School x:schools) {
//			System.out.println(x.getSchoolName());
//		}
	
/// 
//		
//		//update the school
//
//		transaction.begin();
//		School school=manager.find(School.class, 1);
//		if(school!=null&&school.getPrincipal()!=null)
//		{
//			school.setSchoolName("sree bharatheeya vidya bhavan");
//			school.getPrincipal().setPname("Dinesh");
//			manager.merge(school);
//			
//			transaction.commit();
//		}
//		else {
//			System.out.println("invalid school id");
//		}
		//remove school;
		
	transaction.begin();
	School school = manager.find(School.class, 1);
	if(school!=null)
		{
			school.setPrincipal(null);
			manager.remove(school);
		transaction.commit();
		}
		else {
			System.out.println("invalid id");
		}
		
		
		
		
		
		
	
		
	
	}
}


