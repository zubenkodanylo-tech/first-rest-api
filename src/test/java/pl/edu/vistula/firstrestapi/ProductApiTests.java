package pl.edu.vistula.firstrestapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProductApiTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void productLifecycle() throws Exception {
        String url = "/api/v1/products";
        mvc.perform(get(url))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));

        mvc.perform(post(url).contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Notebook\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Notebook"));

        mvc.perform(get(url + "/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Notebook"));

        mvc.perform(put(url + "/1").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"id\":1,\"name\":\"Pencil\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Notebook"));

        mvc.perform(get(url + "/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Pencil"));
        assertThat(jdbc.queryForObject("SELECT NAME FROM PRODUCTS WHERE ID=1", String.class))
                .isEqualTo("Pencil");

        mvc.perform(delete(url + "/1")).andExpect(status().isNoContent());
        mvc.perform(get(url + "/1"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").exists());
        mvc.perform(put(url + "/1").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Pen\"}"))
                .andExpect(status().isNotFound());
        mvc.perform(delete(url + "/1")).andExpect(status().isNotFound());
        assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM PRODUCTS", Integer.class))
                .isZero();
    }
}
