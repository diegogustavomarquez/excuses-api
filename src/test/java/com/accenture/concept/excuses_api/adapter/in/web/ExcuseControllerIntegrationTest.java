package com.accenture.concept.excuses_api.adapter.in.web;

import com.accenture.concept.excuses_api.application.dto.GeneratedExcuseDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DisplayName("ExcuseController - Integration Tests (MockMvc)")
class ExcuseControllerIntegrationTest {

    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private WebApplicationContext webApplicationContext;

    private static final String ROLE = "dev";
    private String baseUrl;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        baseUrl = "/api/v1/excuses";
    }

    @Test
    @DisplayName("Debe obtener una excusa aleatoria simple para rol")
    void testGetRandomExcuse() throws Exception {
        MvcResult result = mockMvc.perform(get(baseUrl + "/random?role=" + ROLE))
                .andExpect(status().isOk())
                .andReturn();
        
        String json = result.getResponse().getContentAsString();
        GeneratedExcuseDTO excuse = objectMapper.readValue(json, GeneratedExcuseDTO.class);
        
        assertNotNull(excuse);
        assertNotNull(excuse.getContexto());
        assertNotNull(excuse.getCausa());
        assertNotNull(excuse.getConsecuencia());
        assertNotNull(excuse.getRecomendacion());
        assertEquals(ROLE, excuse.getRole());
    }

    @Test
    @DisplayName("Debe obtener una excusa con meme para rol")
    void testGetRandomExcuseWithMeme() throws Exception {
        MvcResult result = mockMvc.perform(get(baseUrl + "/random/with-meme?role=" + ROLE))
                .andExpect(status().isOk())
                .andReturn();
        
        String json = result.getResponse().getContentAsString();
        GeneratedExcuseDTO excuse = objectMapper.readValue(json, GeneratedExcuseDTO.class);
        
        assertNotNull(excuse);
        assertNotNull(excuse.getMeme());
        assertNotNull(excuse.getMeme().getText());
        assertEquals(ROLE, excuse.getRole());
    }

    @Test
    @DisplayName("Debe obtener una excusa con ley para rol")
    void testGetRandomExcuseWithLaw() throws Exception {
        MvcResult result = mockMvc.perform(get(baseUrl + "/random/with-law?role=" + ROLE))
                .andExpect(status().isOk())
                .andReturn();
        
        String json = result.getResponse().getContentAsString();
        GeneratedExcuseDTO excuse = objectMapper.readValue(json, GeneratedExcuseDTO.class);
        
        assertNotNull(excuse);
        assertNotNull(excuse.getLaw());
        assertNotNull(excuse.getLaw().getText());
        assertEquals(ROLE, excuse.getRole());
    }

    @Test
    @DisplayName("Debe obtener una excusa ULTRA para rol")
    void testGetUltraExcuse() throws Exception {
        MvcResult result = mockMvc.perform(get(baseUrl + "/ultra?role=" + ROLE))
                .andExpect(status().isOk())
                .andReturn();
        
        String json = result.getResponse().getContentAsString();
        GeneratedExcuseDTO excuse = objectMapper.readValue(json, GeneratedExcuseDTO.class);
        
        assertNotNull(excuse);
        assertNotNull(excuse.getMeme());
        assertNotNull(excuse.getLaw());
        assertEquals(ROLE, excuse.getRole());
    }

    @Test
    @DisplayName("Debe obtener la excusa del día para rol")
    void testGetDailyExcuse() throws Exception {
        MvcResult result = mockMvc.perform(get(baseUrl + "/daily?role=" + ROLE))
                .andExpect(status().isOk())
                .andReturn();
        
        String json = result.getResponse().getContentAsString();
        GeneratedExcuseDTO excuse = objectMapper.readValue(json, GeneratedExcuseDTO.class);
        
        assertNotNull(excuse);
        assertNotNull(excuse.getContexto());
        assertEquals(ROLE, excuse.getRole());
    }

    @Test
    @DisplayName("Debe obtener múltiples excusas para rol (3 llamadas ULTRA independientes)")
    void testGetMultipleExcusesForRole() throws Exception {
        for (int i = 0; i < 3; i++) {
            MvcResult result = mockMvc.perform(get(baseUrl + "/ultra?role=" + ROLE))
                    .andExpect(status().isOk())
                    .andReturn();
            
            String json = result.getResponse().getContentAsString();
            GeneratedExcuseDTO excuse = objectMapper.readValue(json, GeneratedExcuseDTO.class);
            
            assertNotNull(excuse);
            assertEquals(ROLE, excuse.getRole());
        }
    }
}
