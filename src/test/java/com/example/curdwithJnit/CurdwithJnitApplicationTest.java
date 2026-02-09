package com.example.curdwithJnit;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.test.context.SpringBootTest;
//Loads the full application context. This is typically used for integration tests where multiple layers of the application are tested together.
//@ComponentScan discovers Spring beans (services, controllers, repositories, etc.) to manage their lifecycle and dependencies,
//while @EntityScan identifies JPA entities for the persistence context to manage database
@SpringBootTest
@EntityScan(basePackages = "com.example.curdwithJnit.entity")

class CurdwithJnitApplicationTest {

	 @Test
	    void contextLoads() {
	    }
}
