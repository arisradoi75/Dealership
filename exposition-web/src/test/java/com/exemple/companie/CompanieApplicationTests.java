package com.exemple.companie;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// Rulează cu o bază de date în memorie și MockMvc: nu deschide niciun port.
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class CompanieApplicationTests {

    @Autowired
    private MockMvc mvc;
    @Autowired
    private ObjectMapper json;

    @Test
    void rentAndReturnFlow() throws Exception {
        String admin = token("/api/v1/auth/login", """
                {"email":"admin@test.com","password":"admin-test"}""");
        String user = token("/api/v1/auth/register", """
                {"name":"Ana","username":"ana","email":"ana@test.com","password":"p"}""");
        String other = token("/api/v1/auth/register", """
                {"name":"Ion","username":"ion","email":"ion@test.com","password":"p"}""");

        String car = """
                {"licensePlate":"TM01AAA","brand":"Tesla","model":"3","color":"alb","manufactureYear":2022,
                 "fuelType":"Electric","horsepower":200,"dailyPrice":100,"carType":"ELECTRIC"}""";
        mvc.perform(as(user, post("/api/cars/add"), car)).andExpect(status().isForbidden());
        long carId = json.readTree(mvc.perform(as(admin, post("/api/cars/add"), car))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.brand").value("Tesla"))
                .andReturn().getResponse().getContentAsString()).get("id").asLong();
        mvc.perform(as(admin, post("/api/cars/add"), car)).andExpect(status().isConflict());
        mvc.perform(as(user, delete("/api/cars/delete/" + carId), null)).andExpect(status().isForbidden());

        LocalDate start = LocalDate.now().plusDays(1);
        mvc.perform(as(user, post("/api/bookings/rent"), rent(carId, start, start.minusDays(1))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value("End date must be after start date"));

        String body = mvc.perform(as(user, post("/api/bookings/rent"), rent(carId, start, start.plusDays(2))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalPrice").value(180.0))
                .andExpect(jsonPath("$.status").value("ACTIVE"))
                .andExpect(jsonPath("$.user").doesNotExist())
                .andReturn().getResponse().getContentAsString();
        long bookingId = json.readTree(body).get("id").asLong();

        mvc.perform(as(other, post("/api/bookings/rent"), rent(carId, start, start.plusDays(2))))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail").value("Car is already rented"));
        mvc.perform(as(other, post("/api/bookings/" + bookingId + "/return"), null))
                .andExpect(status().isNotFound());
        mvc.perform(as(user, get("/api/bookings/my"), null))
                .andExpect(jsonPath("$[0].bookingId").value(bookingId))
                .andExpect(jsonPath("$[0].licensePlate").value("TM01AAA"));

        mvc.perform(as(user, post("/api/bookings/" + bookingId + "/return"), null))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("COMPLETED"));
        mvc.perform(as(user, post("/api/bookings/" + bookingId + "/return"), null))
                .andExpect(status().isConflict());
        mvc.perform(as(user, get("/api/cars/all"), null))
                .andExpect(jsonPath("$[0].rented").value(false));
        mvc.perform(as(admin, delete("/api/cars/delete/" + carId), null))
                .andExpect(status().isConflict());
    }

    @Test
    void errorsAndCors() throws Exception {
        mvc.perform(get("/api/cars/all")).andExpect(status().isUnauthorized());
        mvc.perform(get("/api/cars/all").header(HttpHeaders.AUTHORIZATION, "Bearer not-a-token"))
                .andExpect(status().isUnauthorized());
        mvc.perform(post("/api/v1/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"admin@test.com\",\"password\":\"wrong\"}"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.detail").value("Invalid email or password"));
        mvc.perform(options("/api/v1/auth/login")
                        .header(HttpHeaders.ORIGIN, "http://localhost:5174")
                        .header(HttpHeaders.ACCESS_CONTROL_REQUEST_METHOD, "POST"))
                .andExpect(status().isOk());

        String body = mvc.perform(post("/api/v1/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"admin@test.com\",\"password\":\"admin-test\"}"))
                .andReturn().getResponse().getContentAsString();
        String refreshToken = json.readTree(body).get("refreshToken").asText();
        String refreshed = mvc.perform(post("/api/v1/auth/refresh").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"refreshToken\":\"" + refreshToken + "\"}"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        assertEquals("admin@test.com", json.readTree(refreshed).get("email").asText());
    }

    private String token(String url, String body) throws Exception {
        JsonNode response = json.readTree(mvc.perform(post(url).contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString());
        return response.get("accessToken").asText();
    }

    private MockHttpServletRequestBuilder as(String token, MockHttpServletRequestBuilder request, String body) {
        request.header(HttpHeaders.AUTHORIZATION, "Bearer " + token);
        return body == null ? request : request.contentType(MediaType.APPLICATION_JSON).content(body);
    }

    private String rent(long carId, LocalDate start, LocalDate end) {
        return "{\"carId\":%d,\"startDate\":\"%s\",\"endDate\":\"%s\"}".formatted(carId, start, end);
    }
}
