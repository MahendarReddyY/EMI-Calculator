package com.example.emi;

import com.example.emi.dto.EmiDto;
import com.example.emi.dto.EmiResponse;
import com.example.emi.service.EmiService;
import org.junit.jupiter.api.*;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@SpringBootTest
class EmiApplicationTests {


	@Test
	void contextLoads() {
	}
	@BeforeAll
	static void beforeAllTests(){
		System.out.println("Starting EMI Test Suite...");
	}


	@Test
	void testCalculateEmi() {
		EmiService service = new EmiService();
		EmiDto dto = new EmiDto(10000, 7.5, 12);
		EmiResponse response = service.emiCalculator(dto);
		assertNotNull(response);
	}

	@AfterEach
	void tearDown() {
		System.out.println("🧹 Test cleanup done.");
	}

	@AfterAll
	static void afterAllTests() {
		System.out.println("🏁 Finished EMI Test Suite.");
	}
}
