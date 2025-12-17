package com.kodnest.thirdSpring;

import org.springframework.stereotype.Component;

@Component
public class ITDepartment implements Department {

	@Override
	public void work() {
		System.out.println("Employee should work under IT Department to build the project");
	}

}
