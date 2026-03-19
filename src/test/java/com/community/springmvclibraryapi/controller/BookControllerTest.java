package com.community.springmvclibraryapi.controller;

import com.community.springmvclibraryapi.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private BookRepository bookRepository;

    @Test
    void testPagination() throws Exception {

        mockMvc.perform(get("/books?page=0&size=2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").exists())
                .andExpect(jsonPath("$.size").value(2));
    }

    @Test
    void testSorting() throws Exception {

        mockMvc.perform(get("/books?page=0&size=5&sort=title,asc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    void testPageNumber() throws Exception {

        mockMvc.perform(get("/books?page=1&size=2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.number").value(1));
    }
}