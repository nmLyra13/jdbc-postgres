package entities;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Order {

	private Long id;
	private Double lalitude;
	private Double longitude;
	private Instant moment;
	private OrderStatus status;

	// Instanciamento de uma lista do tipo Product.
	// lembrando que List é uma interface, não pode ser
	// instanciada, precisa ser criada como uma classe que 
	// implementa a interface.
	private List<Product> products = new ArrayList<>();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Double getLalitude() {
		return lalitude;
	}

	public void setLalitude(Double lalitude) {
		this.lalitude = lalitude;
	}

	public Double getLongitude() {
		return longitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	public Instant getMoment() {
		return moment;
	}

	public void setMoment(Instant moment) {
		this.moment = moment;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	public List<Product> getProducts() {
		return products;
	}

	@Override
	public String toString() {
		return "Order [id=" + id + ", lalitude=" + lalitude + ", longitude=" + longitude + ", moment=" + moment
				+ ", status=" + status + "]";
	}
}
