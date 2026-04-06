package Entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class School {
	@Id
	private int schoolId;
	private String schoolName;
	@OneToOne(cascade = CascadeType.ALL)
	private principal principal;
	public int getSchoolId() {
		return schoolId;
	}
	public void setSchoolId(int schoolId) {
		this.schoolId = schoolId;
	}
	public String getSchoolName() {
		return schoolName;
	}
	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}
	public principal getPrincipal() {
		return principal;
	}
	public void setPrincipal(principal principal) {
		this.principal = principal;
	}
	

}
