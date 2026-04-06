package Entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Studentsss {
	@Id
	private int sid;
	private String sname;
	private int sAge;
	@ManyToMany(mappedBy = "studentsss",cascade = CascadeType.PERSIST)
	private Set<Subjectsss>subjectsss=new HashSet<Subjectsss>();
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
	public int getsAge() {
		return sAge;
	}
	public void setsAge(int sAge) {
		this.sAge = sAge;
	}
	public Set<Subjectsss> getSubjectsss() {
		return subjectsss;
	}
	public void setSubjectsss(Set<Subjectsss> subjectsss) {
		this.subjectsss = subjectsss;
	}
	public void addSubject(Subjectsss sub)
	{
		subjectsss.add(sub);
		sub.getStudentsss().add(this);
	}
	

}
