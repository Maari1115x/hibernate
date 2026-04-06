package driver;

import Entity.Product;
import Entity.Reviews;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ReviewManagement {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("karthikeya");
		System.out.println(emf);
		EntityManager manager=emf.createEntityManager();
		System.out.println("emf created");
		EntityTransaction transaction=manager.getTransaction();
		System.out.println("transaction created");
//		Product product=new Product();
//		product.setProductId(1);
//		product.setProductName("tv");
//		product.setPrice(39000);
//		Reviews reviews1=new Reviews();
//		reviews1.setReviewId(101);
//		reviews1.setName("good quality");
//		Reviews reviews2=new Reviews();
//		reviews2.setReviewId(201);
//		reviews2.setName("good quality");
//		transaction.begin();
//		reviews1.setProduct(product);
//		reviews2.setProduct(product);
//		manager.persist(product);
//		manager.persist(reviews1);
//		manager.persist(reviews2);
//		transaction.commit();
		//update review;
//		transaction.begin();
//		Reviews reviews = manager.find(Reviews.class, 101);
//		if(reviews!=null)
//		{  reviews.setName("worst product");
//			manager.merge(reviews);
//			transaction.commit();
//		}
//		
		//delete review
		transaction.begin();
		Reviews r2 = manager.find(Reviews.class, 101);
		if(r2!=null)
		{
			manager.remove(r2);
			transaction.commit();
		}
		
	}

}
