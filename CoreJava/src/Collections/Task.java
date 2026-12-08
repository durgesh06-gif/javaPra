package Collections;

public class Task {

	private String name;
	private int complationtime;
	public Task() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Task(String name, int complationtime) {
		super();
		this.name = name;
		this.complationtime = complationtime;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getComplationtime() {
		return complationtime;
	}
	public void setComplationtime(int complationtime) {
		this.complationtime = complationtime;
	}
}
