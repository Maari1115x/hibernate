package driver;

import java.util.ArrayList;
import java.util.List;

import Entity.Account;
import Entity.Banks;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class BanksOfIndia {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("karthikeya");
		System.out.println(emf);
		EntityManager manager=emf.createEntityManager();
		System.out.println("emf created");
		EntityTransaction transaction=manager.getTransaction();
		System.out.println("transaction created");
//        Banks banks=new Banks();
//        banks.setBid(3);
//        banks.setBname("axis");
//        Account account=new Account();
//        account.setAcid(301);
//        account.setAccountHolder("gaurab");
//        account.setBalance(10000);
//        Account account1=new Account();
//        account1.setAcid(302);
//        account1.setAccountHolder("dinesh");
//        account1.setBalance(10000);
//        List<Account>accounts=new ArrayList<Account>();
//        accounts.add(account1);
//        accounts.add(account);
//        transaction.begin();
//        banks.setAccount(accounts);
//        account.setBanks(banks);
//        account1.setBanks(banks);
//        manager.persist(account);
//        manager.persist(account1);
//        manager.persist(banks);
//        transaction.commit();
		//update bank;
//		transaction.begin();
//		Banks banks = manager.find(Banks.class, 3);
//		if(banks!=null && banks.getAccount()!=null)
//		{
//			banks.setBname("andhra pragathi bank");
//			for (Account account : banks.getAccount()) {
//				account.setBanks(banks);
//			}
//			manager.merge(banks);
//			transaction.commit();
//		}
		//update account;
//		transaction.begin();
//		Account account=manager.find(Account.class, 101);
//		if(account!=null&&account.getBanks()!=null)
//		{
//			account.setBalance(500000);
//		}
//		manager.merge(account.getBanks());
//		transaction.commit();
         //delete account;
//		transaction.begin();
//		Account account = manager.find(Account.class, 101);
//		if(account!=null&&account.getBanks()!=null)
//		{
//			manager.remove(account);
//			manager.merge(account.getBanks());
//			transaction.commit();
//			
//		}
		//delete bank;
		transaction.begin();
		Banks banks=manager.find(Banks.class, 2);
		{
			if(banks!=null)
			{
				manager.remove(banks);
				transaction.commit();
			}
		}
		
		
		
	}

}
