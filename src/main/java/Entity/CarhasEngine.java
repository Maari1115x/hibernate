package Entity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class CarhasEngine {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("karthikeya");
		System.out.println(emf);
		EntityManager manager=emf.createEntityManager();
		System.out.println("emf created");
		EntityTransaction transaction=manager.getTransaction();
		System.out.println("transaction created");
//		Cars cars=new Cars();
//		cars.setCarId(3);
//		cars.setCarName("shift");
//		cars.setCarPrice(8900900);
//		Enginee enginee=new Enginee();
//		enginee.setEngineid(103);
//		enginee.setEnginetype("petrol");
//		enginee.setCC(1400);
//		transaction.begin();
//		cars.setEnginee(enginee);
//		enginee.setCars(cars);
//		manager.persist(enginee);
//		manager.persist(cars);
//		transaction.commit();
		//update the car & engine 
//		transaction.begin();
//		Cars cars= manager.find(Cars.class, 1);
//		if(cars!=null&& cars.getEnginee()!=null)
//		{
//			cars.setCarName("supra");
//			cars.getEnginee().setEnginetype("petrol+gas");
//			manager.merge(cars);
//			transaction.commit();
//		}
		//update engine and car;
//		transaction.begin();
//		Enginee enginee = manager.find(Enginee.class, 101);
//		if(enginee!=null&&enginee.getCars()!=null)
//		{
//			enginee.setEnginetype("nitroGas");
//			enginee.getCars().setCarName("NTorQ");
//			manager.merge(enginee);
//			transaction.commit();
//		}
		//delete car
//		transaction.begin();
//		Cars cars = manager.find(Cars.class, 1);
//		if(cars!=null)
//		{
//			manager.remove(cars);
//			transaction.commit();
//		}
		//delete engine
		transaction.begin();
		Enginee enginee = manager.find(Enginee.class, 103);
		if(enginee!=null)
		{
			manager.remove(enginee);
			transaction.commit();
		}
		
		
		
	}

}
