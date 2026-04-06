package driver;

import java.util.ArrayList;
import java.util.List;

import Entity.Accounts;
import Entity.Bank;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ReservebankofIndiaa {
	public static void main(String[] args) {
			EntityManagerFactory emf = Persistence.createEntityManagerFactory("karthikeya");
			System.out.println(emf);
			EntityManager manager=emf.createEntityManager();
			System.out.println("emf created");
			EntityTransaction transaction=manager.getTransaction();
			System.out.println("transaction created");
//			Bank bank=new Bank();
//			bank.setBid(3);
//			bank.setBname("ICCI");
//			Accounts account1=new Accounts();
//			account1.setAcid(301);
//			account1.setName("gourab");
//			account1.setBalance(60000);
//			Accounts account2=new Accounts();
//			account2.setAcid(302);
//			account2.setName("reddy");
//			account2.setBalance(970000);
//			List<Accounts>account=new ArrayList<Accounts>();
//			account.add(account1);
//			account.add(account2);
//			transaction.begin();
//			bank.setAccounts(account);
//			manager.persist(bank);
//			manager.persist(account1);
//			manager.persist(account2);
//			transaction.commit();
     //fetch bank can all accounts
//			Bank bank =manager.find(Bank.class, 1);
//			if(bank!=null&&bank.getAccounts()!=null)
//			{
//				for(Accounts accounts:bank.getAccounts())
//				{
//					System.out.println(bank.getBname()+"has"+accounts.getName()+"account");
//				}
//			} else {
//			System.out.println("invalid id!!!!");
//			}
//			Accounts accounts=manager.find(Accounts.class, 102);
//			if(accounts!=null)
//			{
//				System.out.println(accounts.getName());
//			}
//			else {
//				System.out.println("invalid id");
//			}
			//updating  one account;
////			Accounts toupdate=null;
////			transaction.begin();
////			Bank bank=manager.find(Bank.class, 1);
////			Accounts accounts=manager.find(Accounts.class,101);
////			if(bank!=null&&accounts!=null&&bank.getAccounts()!=null)
////for (Accounts account : bank.getAccounts()) {
////	if(account.getAcid()==accounts.getAcid())
////	{
////		toupdate=account;
////		break;
////	}
////	
////}
//			toupdate.setName("karthikeya raj");
//			manager.merge(bank);
//			manager.merge(toupdate);
//			transaction.commit();
//			transaction.begin();
			//not working 
//			Accounts accounts=manager.find(Accounts.class,101);
//			Bank bank=manager.find(Bank.class, 1);
//			if(bank!=null&&accounts!=null)
//			{
//				bank.getAccounts().remove(accounts);
//				manager.merge(bank);
//				manager.merge(accounts);
//				transaction.commit();
//			}
			//to remove bank;
			transaction.begin();
			Bank bank = manager.find(Bank.class, 1);
			if(bank!=null)
			{
				manager.remove(bank);
				transaction.commit();
			}
			
			
			
		
			
			
			
			
			
			
			
			
			
			
	}

}
