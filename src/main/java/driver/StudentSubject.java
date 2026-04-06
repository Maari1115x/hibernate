package driver;

import java.util.ArrayList;
import java.util.List;

import Entity.Students;
import Entity.Subjects;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class StudentSubject {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("karthikeya");
		System.out.println(emf);
		EntityManager manager=emf.createEntityManager();
		System.out.println("emf created");
		EntityTransaction transaction=manager.getTransaction();
		System.out.println("transaction created");
		//inserting data
//			Students students=new Students();
//			students.setSid(2);
//			students.setSname("karthikeya");
//			students.setSage(22);
//			
//			Subjects sub1=new Subjects();
//			sub1.setId(201);
//			sub1.setName("sql");
//			
//			Subjects sub2=new Subjects();
//			sub2.setId(202);
//			sub2.setName("web technologies");
//			
//			List<Subjects> subj=new ArrayList<Subjects>();
//			subj.add(sub1);
//			subj.add(sub2);
//			
//			transaction.begin();
//			students.setSubject(subj);
//			manager.persist(sub1);
//			manager.persist(students);
//			manager.persist(sub2);
//			transaction.commit();   
			
			//adding new student for existing subject along with new subject
			
//			Students st=new Students();
//			st.setSid(3);
//			st.setSname("pranavi");
//			st.setSage(24);
//			
//			Subjects sub1=new Subjects();
//			sub1.setId(103);
//			sub1.setName("spring");
//			
//			List<Subjects> subjects=new ArrayList<Subjects>();
//			subjects.add(sub1);
//			
//			transaction.begin();
//			Subjects sub2=manager.find(Subjects.class, 101);
//			Subjects sub3=manager.find(Subjects.class, 102);
//			subjects.add(sub2);
//			subjects.add(sub3);
//			st.setSubject(subjects);
//			manager.persist(st);
//			manager.persist(sub1);
//			transaction.commit();    
		//fetching students will fetch subjects
		
//			Students students=manager.find(Students.class, 2);
//			if(students!=null && students.getSubject()!=null) {
//				for(Subjects subjects : students.getSubject()) {
//					System.out.println(students.getSname()+" is studying "+subjects.getName());
//					
//				}
//			}    
			
			//update students
//			transaction.begin();
//			Students st=manager.find(Students.class, 1);
//			if(st!=null) {
//				st.setSname("pranavi prasad");
//				manager.merge(st);
//				transaction.commit();
//				
//			}   
			
			//delete students
			
			transaction.begin();
			Students st=manager.find(Students.class, 1);
			if(st!=null) {
				manager.remove(st);
				transaction.commit();
				
			}    
			
	}
	}


