package org.springframework.samples.petclinic.web;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.test.context.junit.jupiter.web.SpringJUnitWebConfig;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@SpringJUnitWebConfig(locations = { "classpath:spring/mvc-test-config.xml", "classpath:spring/mvc-core-config.xml" })
class OwnerControllerTest {

	@Autowired
	OwnerController ownerController;

	@Autowired
	ClinicService clinicService;
	
	MockMvc mockMvc;

	@BeforeEach
	void setUp() throws Exception {
		mockMvc = MockMvcBuilders.standaloneSetup(ownerController).build();
	}

	@Test
	void findByNameNotFoundTest() throws Exception {
		mockMvc.perform(get("/owners").param("lastName", "Don't find me!")) //
			.andExpect(status().isOk()) //
			.andExpect(view().name("owners/findOwners")); //
	}

	@Test
	void initCreationFormTest() throws Exception {
		mockMvc.perform(get("/owners/new")) //
			.andExpect(status().isOk()) //
			.andExpect(model().attributeExists("owner")) //
			.andExpect(view().name("owners/createOrUpdateOwnerForm"));
	}

}
