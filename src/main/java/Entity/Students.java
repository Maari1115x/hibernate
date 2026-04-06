package Entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Students {
	@Id
	private int sid;
	private String sname;
	private int sage;
	@ManyToMany
	private List<Subjects>subject;
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public int getSage() {
		return sage;
	}
	public void setSage(int sage) {
		this.sage = sage;
	}
	public List<Subjects> getSubject() {
		return subject;
	}
	public void setSubject(List<Subjects> subject) {
		this.subject = subject;
	}
	
	
	

}
