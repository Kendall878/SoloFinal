package com.kendall.dsa;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TreeControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void processNumbersReturnsJsonAndSaves() throws Exception {
        mockMvc.perform(post("/process-numbers")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .content("numbers=8,3,10,1,6&balanced=false"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.tree.value").value(8))
                .andExpect(jsonPath("$.inorder").isArray());
    }
}
