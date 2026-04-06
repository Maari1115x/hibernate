package Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class principal {
	@Id
	private int pid;
	private String pname;
	private int age;
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	

}
