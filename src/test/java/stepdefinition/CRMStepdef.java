package stepdefinition;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class CRMStepdef {
	
	@Before(value ="@SmokeTest",order=1)
	public  void readSmokePropertyFile(){
		System.out.println("read from property file");
	}
	
	@Before(value ="@SmokeTest",order=2)
	public void initBrowChrome(){
		System.out.println("initialize chromee");
	}
	
	@Before(value ="@SmokeTest",order=3)
	public void initBrowDB(){
		System.out.println("initialize DB");
	}
	
	@Before(value ="@RgressionTest",order=1)
	public  void readregressonPropertyFile(){
		System.out.println("read from property file");
	}
	
	@Before(value ="@RgressionTest",order=2)
	public void initBrowedge(){
		System.out.println("initialize chromee");
	}
	
	@Before(value ="@RgressionTest",order=3)
	public void initBrowedgeDB(){
		System.out.println("initialize DB");
	}
	
//	@Before(",order=1)
//	public  void readPropertyFile(){
//		System.out.println("read from property file");
//	}
//	
//	@Before(order=2)
//	public void initBrowChrome(){
//		System.out.println("initialize chromee");
//	}
//	
//	@Before(order=3)
//	public void initBrowDB(){
//		System.out.println("initialize DB");
//	}
	
	
//	@Before("@SmokeTest")
//	public static void initBrowChrome(){
//		System.out.println("initialize chromee");
//	}
//	
//	@Before("@RegressionTest")
//	public static void initBrowEdge(){
//		System.out.println("initialize Edge");
//	}
//	
	
	@Given("User is logged in")
	public void user_is_logged_in() {
		System.out.println("User is logged in");
	    
	}
	
//	@Given("User is on logged in")
//	public void user_is_on_logged_in() {
//		System.out.println("User is on logged in");
//	}
	
	@When("User create a new contact")
	public void user_create_a_new_contact() {
		System.out.println("User create a new contact");
	}
	
	@When("User view contact details")
	public void user_view_contact_details() {
		System.out.println("User view contact details");
	}
	
	
	@When("User delete a contact")
	public void user_delete_a_contact() {
		System.out.println("User delete contact");
	}

	@When("User create a new Tasks")
	public void user_create_a_new_tasks() {
		System.out.println("User ceate new tasks");
	}
	
	@When("User view Tasks details")
	public void user_view_tasks_details() {
		System.out.println("User view tasks details");
	}

	
	@When("User delete a Tasks")
	public void user_delete_a_tasks() {
		System.out.println("User detele tasks details");
	    
	}
	
}
