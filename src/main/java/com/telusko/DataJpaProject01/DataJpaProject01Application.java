package com.telusko.DataJpaProject01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.telusko.DataJpaProject01.service.VaccineServiceImpl;
import com.telusko.DataJpaProject01.view.ResultView1;


@SpringBootApplication
public class DataJpaProject01Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(DataJpaProject01Application.class, args);
	
		VaccineServiceImpl service = container.getBean(VaccineServiceImpl.class);

	service.fetchByVaccineCostLessThan(695546.5, ResultView1.class)
	.forEach(v->System.out.println(v.getVaccineName()+ " "+v.getVaccineCompany()));
	}

}
