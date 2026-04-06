package driver;

import Entity.Studentsss;
import Entity.Subjectsss;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class studentsubjects {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("karthikeya");
		System.out.println(emf);
		EntityManager manager=emf.createEntityManager();
		System.out.println("emf created");
		EntityTransaction transaction=manager.getTransaction();
		System.out.println("transaction created");
//		Subjectsss subjectsss=new Subjectsss();
//		subjectsss.setSubid(301);
//		subjectsss.setSubname("webtechnology");
//		Subjectsss subjectsss1=new Subjectsss();
//		subjectsss1.setSubid(302);
//		subjectsss1.setSubname("spring");
//		Studentsss studentsss=new Studentsss();
//		studentsss.setSid(3);
//		studentsss.setSname("murali krishna");
//		studentsss.setsAge(25);
//		transaction.begin();
//		studentsss.addSubject(subjectsss);
//		studentsss.addSubject(subjectsss1);
//		manager.persist(studentsss);
//		transaction.commit();
		//update student;
//		transaction.begin();
//		Studentsss s1 = manager.find(Studentsss.class, 1);
//		if(s1!=null&& s1.getSubjectsss()!=null)
//		{
//			s1.setSname("advance java");
//			manager.merge(s1);
//			transaction.commit();
//			
//		}
		//update subject;
//		transaction.begin();
//		Subjectsss subjectsss=manager.find(Subjectsss.class, 101);
//		if(subjectsss!=null&&subjectsss.getStudentsss()!=null)
//		{
//				subjectsss.setSubname("django");
//					manager.merge(subjectsss);
//					transaction.commit();
//					
//		}
		//delete subject along with all aassociated alla the stuudents
//		transaction.begin();
//		Subjectsss subjectsss=manager.find(Subjectsss.class,103);
//		if(subjectsss!=null&&subjectsss.getStudentsss()!=null)
//		{
//			for (Studentsss studentsss :subjectsss.getStudentsss() ) {
//				studentsss.setSubjectsss(null);
//			}
//			manager.remove(subjectsss);
//			transaction.commit();
//		}
		//delete student;
		transaction.begin();
		Studentsss studentsss = manager.find(Studentsss.class, 1);
		if (studentsss!=null&&studentsss.getSubjectsss()!=null) {
			for (Subjectsss subjectsss : studentsss.getSubjectsss())
			{
				subjectsss.setStudentsss(null);
			}
			manager.remove(studentsss);
			transaction.commit();
			
		}
		
		
		
	}

}
