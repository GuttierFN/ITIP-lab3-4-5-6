package org.example.Itiplab3.controller;

import org.example.Itiplab3.security.JwtAuthenticationFilter;
import org.example.Itiplab3.security.JwtService;
import org.example.Itiplab3.service.NotificationService;
import org.example.Itiplab3.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = {UserController.class, NotificationController.class})
@AutoConfigureMockMvc(addFilters = false)
class ControllersWebTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private UserService userService;

    @MockBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @MockBean
    private NotificationService notificationService;

    @Test
    @WithMockUser(roles = "USER")
    void shouldReturnOkForUsersAll() throws Exception {
        when(userService.getUsers()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/users/all"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldReturnOkForNotificationsAll() throws Exception {
        when(notificationService.getAllNotifications()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/notifications/all"))
                .andExpect(status().isOk());
    }
}

