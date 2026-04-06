package Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Banks {
	@Id
	private int bid;
	private String bname;
	@OneToMany(mappedBy = "banks",cascade = CascadeType.ALL)
	private List<Account>account;
	public int getBid() {
		return bid;
	}
	public void setBid(int bid) {
		this.bid = bid;
	}
	public String getBname() {
		return bname;                        
	}
	public void setBname(String bname) {
		this.bname = bname;
	}
	public List<Account> getAccount() {
		return account;
	}
	public void setAccount(List<Account> account) {
		this.account = account;
	}

}
