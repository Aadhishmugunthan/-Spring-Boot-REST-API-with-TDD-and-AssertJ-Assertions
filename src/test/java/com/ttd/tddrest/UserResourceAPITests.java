package com.ttd.tddrest;


import org.assertj.core.api.Assertions;
import org.json.JSONArray;
import org.junit.jupiter.api.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@WebMvcTest(UserResource.class)
public class UserResourceAPITests {

    @Autowired
    MockMvcTester mvc;
    @Test
    void get_ExistingUser_ShowReturn_200_Ok() {
        assertThat(mvc.get().uri("/users/{userId}",InMemoryUserService.EXISTING_USER_ID).
                accept(MediaType.APPLICATION_JSON))
                .hasStatus(HttpStatus.OK);
    }
}
