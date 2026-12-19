package ma.ens.springbash;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class SpringBashApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextAndEndpointsWork() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("RUNNING"))
                .andExpect(jsonPath("$.port").value(8085));

        mockMvc.perform(post("/api/notes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"serviceName\":\"ens-springbash\",\"version\":\"1.0.0\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("ens-springbash")));

        mockMvc.perform(get("/api/notes"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("ens-springbash")));
    }
}
