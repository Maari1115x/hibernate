package Entity;



import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Cars {
	@Id
	private int carId;
	private String carName;
	private int CarPrice;
	@OneToOne(mappedBy = "cars")
	private Enginee enginee;
	public int getCarId() {
		return carId;
	}
	public void setCarId(int carId) {
		this.carId = carId;
	}
	public String getCarName() {
		return carName;
	}
	public void setCarName(String carName) {
		this.carName = carName;
	}
	public int getCarPrice() {
		return CarPrice;
	}
	public void setCarPrice(int carPrice) {
		CarPrice = carPrice;
	}
	public Enginee getEnginee() {
		return enginee;
	}
	public void setEnginee(Enginee enginee) {
		this.enginee = enginee;
	}

}
