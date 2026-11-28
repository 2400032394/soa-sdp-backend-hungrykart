
package com.klef.soa.sdp.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest(properties = {
    "eureka.client.enabled=false",
    "eureka.client.register-with-eureka=false",
    "eureka.client.fetch-registry=false"
})
@AutoConfigureMockMvc
public class UserServiceIntegrationTest
{
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private String getJWTToken() throws Exception
    {
        String loginRequest =
                "{\"email\":\"admin@gmail.com\",\"password\":\"admin\"}";

        MvcResult result = mockMvc.perform(
                post("/user/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loginRequest))
                .andExpect(status().isOk())
                .andReturn();

        JsonNode jsonNode = objectMapper.readTree(
                result.getResponse().getContentAsString());

        JsonNode tokenNode = jsonNode.get("token");

        assertNotNull(tokenNode);

        String token = tokenNode.asText();

        assertFalse(token.isBlank());

        return token;
    }

    @Test
    void testPublicTestAPI() throws Exception
    {
        mockMvc.perform(get("/user/test"))
                .andExpect(status().isOk());

        System.out.println("Public Test API Passed");
    }

    @Test
    void testValidLogin() throws Exception
    {
        String token = getJWTToken();

        assertNotNull(token);
        assertFalse(token.isBlank());

        System.out.println("Valid Login and JWT Generation Passed");
    }

    @Test
    void testInvalidLogin() throws Exception
    {
        String loginRequest =
                "{\"email\":\"wrong@gmail.com\",\"password\":\"wrong\"}";

        mockMvc.perform(
                post("/user/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loginRequest))
                .andExpect(status().isUnauthorized());

        System.out.println("Invalid Login Test is Passed");
    }

    @Test
    void testNoJWTToken() throws Exception
    {
        mockMvc.perform(get("/user/displayall"))
                .andExpect(status().isUnauthorized());

        System.out.println("Missing JWT Test Passed");
    }

    @Test
    void testInvalidJWT() throws Exception
    {
        mockMvc.perform(
                get("/user/displayall")
                .header("Authorization", "Bearer invalid-token"))
                .andExpect(status().isUnauthorized());

        System.out.println("Invalid JWT Test Passed");
    }

    @Test
    void testValidJWTProtectedAPI() throws Exception
    {
        String token = getJWTToken();

        mockMvc.perform(
                get("/user/displayall")
                .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());

        System.out.println("Valid JWT Protected API Passed");
    }

    @Test
    void testUserWithoutJWT() throws Exception
    {
        mockMvc.perform(get("/user/display/1"))
                .andExpect(status().isUnauthorized());

        System.out.println("User API Without JWT Passed");
    }

    @Test
    void testHomeAPI() throws Exception
    {
        mockMvc.perform(get("/user/"))
                .andExpect(status().isOk());

        System.out.println("Home API Passed");
    }
}
