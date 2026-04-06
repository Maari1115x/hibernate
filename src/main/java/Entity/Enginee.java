package Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
@Entity
public class Enginee {
	@Id
	private int engineid;
	private String Enginetype;
	private int CC;
	@OneToOne
	private Cars cars;
	public int getEngineid() {
		return engineid;
	}
	public void setEngineid(int engineid) {
		this.engineid = engineid;
	}
	public String getEnginetype() {
		return Enginetype;
	}
	public void setEnginetype(String enginetype) {
		Enginetype = enginetype;
	}
	public int getCC() {
		return CC;
	}
	public void setCC(int cC) {
		CC = cC;
	}
	public Cars getCars() {
		return cars;
	}
	public void setCars(Cars cars) {
		this.cars = cars;
	}

}
