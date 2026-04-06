package driver;

import java.util.List;

import Entity.Car;
import Entity.Engine;
import Entity.Teacher;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class driver3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("karthikeya");
		System.out.println(emf);
		EntityManager manager=emf.createEntityManager();
		System.out.println("emf created");
		EntityTransaction transaction=manager.getTransaction();
		System.out.println("transaction created");
		
//		Query query=manager.createQuery("select t from Teacher t where "+"t.age=:age and t.name=:name");
//		query.setParameter("age", 25);
//		query.setParameter("name", "karthikeya");
//		
//		List<Teacher>result=query.getResultList();
//		
//		for(Teacher x:result) {
//			System.out.println(x.getName());
//		}
//		Car car=new Car();
//		car.setId(102);
//		car.setName("bmw");
//		car.setPrice(500000);
//		Engine engine=new Engine();
//		engine.setEid(2);
//		engine.setType("diesel");
//		engine.setCc(14000);
//		transaction.begin();
//		car.setEngine(engine);
//		manager.persist(engine);
//		manager.persist(car);
//		transaction.commit();
//		Car car=manager.find(Car.class, 101);
//		if(car!=null && car.getEngine()!=null)
//		{
//			System.out.println(car.getName()+" has "+car.getEngine().getType()+" Engine ");
//		}
//		if(car!=null) {
//			System.out.println(car.getId()+" "+car.getName()+" "+car.getPrice());
//		}
//		Engine engine=manager.find(Engine.class,1);
//		if(engine!=null) {
//			System.out.println(engine.getEid()+"  "+engine.getType()+" " + engine.getCc() );
//		}
		
		
		
		
		
		
		
		//update car and engine
//		transaction.begin();
//		Car car=manager.find(Car.class, 101);
//		if(car!=null&&car.getEngine()!=null)
//		{
//			car.setName("maruthi suziki");
//			car.getEngine().setType("petrol+gas");
//			manager.merge(car);
//			manager.merge(car.getEngine());
//			transaction.commit();
//		}
//		else {
//			System.out.println("invalid car details");
//		}
		//update car 
		transaction.begin();
		Car car=manager.find(Car.class, 102);
		car.setName("supra");
		car.setPrice(30000000);
		manager.merge(car);
		transaction.commit();
		//to remove car
//		transaction.begin();
//		Car car=manager.find(Car.class, 102);
//		if(car!=null)
//		{
//			manager.remove(car);
//			transaction.commit();
//		}
		//delete engine;
		//this will not delete engine;
//		transaction.begin();
//	    Engine engine=manager.find(Engine.class, 1);
//	    if(engine!=null)
//	    {
//	    	System.out.println("engine is present");
//	    	manager.remove(engine);
//	    	transaction.commit();
//	    }
		//delete engine it will work;
	
		  
//		transaction.begin();
//		Car car = manager.find(Car.class, 101);
//		Engine engine=manager.find(Engine.class, 1);
//		if(car!=null&&engine!=null)
//		{
//			car.setEngine(null);
//			manager.merge(car);
//			System.out.println("engine is present");
//			manager.remove(engine);
//			transaction.commit();
//		}
	}

}


	
