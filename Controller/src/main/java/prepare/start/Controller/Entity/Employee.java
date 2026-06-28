package prepare.start.Controller.Entity;


import org.springframework.stereotype.Service;

@Service
public class Employee {

	private String emp_id;
	private String name;
	private String department;
	
	
	public Employee() {
		super();
	}
	public Employee(String emp_id, String name, String department) {
		super();
		this.emp_id = emp_id;
		this.name = name;
		this.department = department;
	}
	public String getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	@Override
	public String toString() {
		return "Employee {emp_id:" + emp_id + ", name:" + name + ", department:" + department + "}";
	}
	
	
}
