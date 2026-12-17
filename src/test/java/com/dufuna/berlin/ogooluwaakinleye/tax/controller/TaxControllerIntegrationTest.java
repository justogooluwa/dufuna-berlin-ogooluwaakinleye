package com.dufuna.berlin.ogooluwaakinleye.tax.controller;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:apittest;DB_CLOSE_DELAY=-1",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
@AutoConfigureMockMvc
class TaxControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldCalculateTaxThroughRestApi() throws Exception {

        mockMvc.perform(post("/api/tax/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "income": 50000
                        }
                        """))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.income").value(50000))
                .andExpect(jsonPath("$.tax").value(7862.81));
    }

    @Test
    void shouldCalculateTaxUsingGetRequest() throws Exception {

        mockMvc.perform(get("/api/tax/calculate")
                        .param("income", "50000"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.income").value(50000))
                .andExpect(jsonPath("$.tax").value(7862.81));
    }

    @Test
    void shouldRejectNegativeIncome() throws Exception {

        mockMvc.perform(post("/api/tax/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "income": -5000
                        }
                        """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnTaxBrackets() throws Exception {

        mockMvc.perform(get("/api/tax/brackets"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(5));
    }
}
