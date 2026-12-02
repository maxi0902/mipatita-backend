package cl.mipatita.backend;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

/** Revisa que la aplicacion arranque completa (Spring, JPA, SQLite y seguridad). */
@SpringBootTest
@TestPropertySource(properties = {
		"spring.datasource.url=jdbc:sqlite:target/mipatita-test.db",
		"spring.jpa.hibernate.ddl-auto=create-drop",
		"spring.jpa.show-sql=false"
})
class MipatitaBackendApplicationTests {

	@Test
	void contextLoads() {
	}

}
