package com.kodnest.thirdSpring;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class SalesDepartment implements Department {

	@Override
	public void work() {
		System.out.println("Employee Should work in Sales Deaprtment to reach the Target");
	}

}
