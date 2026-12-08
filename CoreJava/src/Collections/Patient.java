package Collections;

public class Patient {
	
	private String name;
	private boolean emergency=false;
	public Patient() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Patient(String name, boolean emergency) {
		super();
		this.name = name;
		this.emergency = emergency;
	}
	@Override
	public String toString() {
		return "Patient [name=" + name + ", emergency=" + emergency + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public boolean isEmergency() {
		return emergency;
	}
	public void setEmergency(boolean emergecy) {
		this.emergency = emergency;
	}

}
