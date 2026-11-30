package com.project.careerOs.Integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@AutoConfigureMockMvc 
@SpringBootTest 
public class AuthApiIntegrationTest {
    
    @Autowired 
    private MockMvc mockMvc;

    @Test
    void signUp_registersSuccessfully() throws Exception{
        String responseBody = """
                {
                    "username":"Test",
                    "email":"test5@gmail.com",
                    "mobile":"9999988888",
                    "password":"123456"
                }
                """;

        mockMvc.perform(MockMvcRequestBuilders.post("/api/auth/signUp")
                                                .contentType(MediaType.APPLICATION_JSON)
                                                .content(responseBody))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().string("Registered Successfully"));
    }
}
