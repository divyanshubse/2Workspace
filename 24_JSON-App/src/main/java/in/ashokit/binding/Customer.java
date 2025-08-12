package in.ashokit.binding;

public class Customer {

	private Integer id;
	private String name;
	private Long phne;

	public Integer getId() {
		return id;
	}

	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", phne=" + phne + "]";
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getPhne() {
		return phne;
	}

	public void setPhne(Long phne) {
		this.phne = phne;
	}

}
