package com.firstapp.first_spring_app;

import com.firstapp.first_spring_app.model.Address;
import com.firstapp.first_spring_app.model.Employee;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FirstSpringAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(FirstSpringAppApplication.class, args);

		System.out.println("Hey there! Welcome to my first Spring Boor application!!");
		//tight coupling
		//Employee emp=new Employee();
		//emp.id=123;
		//emp.name="Sand";
		//emp.desgination="Fresher";
		//emp.emailId="abc@gmail.com";

		//Address a1=new Address();
		//a1.doorNo=34;
		//a1.streetName="New Building";
		//a1.city="Banglore";
		//a1.pincode=256723;

		//emp.address=a1;
		//System.out.print("Emp1 is "+emp);
		//System.out.print("Address is "+a1);

		//LOOSE COUPLING
		//1->Setter Injection
		Employee emp2=new Employee();
		emp2.setId(2033);
		emp2.setName("Aya");
		emp2.setDesignation("Manager");
		emp2.setEmailId("managae123@gmail.com");

		Address ad1=new Address();
		ad1.setDoorNo(13);
		ad1.setStreetName("church Stree");
		ad1.setPincode(23452);
		ad1.setCity("Cile");

		emp2.setAddress(ad1);
		emp2.getAddress().setDoorNo(23);
		System.out.print("Emp : "+ emp2);
		System.out.print("Address :"+ad1);
	}
}
