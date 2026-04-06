package Entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Subjectsss {
	@Id
	private int subid;
	private String Subname;
	@ManyToMany(cascade = CascadeType.ALL)
	private Set<Studentsss>studentsss=new HashSet<Studentsss>();
	public int getSubid() {
		return subid;
	}
	public void setSubid(int subid) {
		this.subid = subid;
	}
	public String getSubname() {
		return Subname;
	}
	public void setSubname(String subname) {
		Subname = subname;
	}
	public Set<Studentsss> getStudentsss() {
		return studentsss;
	}
	public void setStudentsss(Set<Studentsss> studentsss) {
		this.studentsss = studentsss;
	}
	
	
	
	

}
