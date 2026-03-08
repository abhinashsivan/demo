package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.controller.SampleController;

@SpringBootTest
class SampleTestApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void testHelloMethod() {
		SampleController controller = new SampleController();
		String result = controller.hello();
		assertEquals("Hello, World!", result);
	}

}
