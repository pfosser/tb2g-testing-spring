package org.springframework.samples.petclinic.sfg;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@ActiveProfiles({ "laurel-properties" })
@TestPropertySource("classpath:laurel.properties")
@SpringJUnitConfig(classes = { LaurelPropertiesWordProducerTest.TestConfig.class })
class LaurelPropertiesWordProducerTest {

	@Profile("laurel-properties")
	@Configuration
	@ComponentScan("org.springframework.samples.petclinic.sfg")
	static class TestConfig {
	}

	@Autowired
	HearingInterpreter hearingInterpreter;

	@Test
	void testWhatIheard() {
		String word = hearingInterpreter.whatIHeard();

		assertEquals("LAURel", word);
	}
}
