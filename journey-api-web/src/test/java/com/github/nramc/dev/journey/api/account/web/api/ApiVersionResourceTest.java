package com.github.nramc.dev.journey.api.account.web.api;

import com.github.nramc.dev.journey.api.infrastructure.actuator.ApplicationProperties;
import com.github.nramc.dev.journey.api.infrastructure.security.WebSecurityTestContext;
import com.github.nramc.dev.journey.api.shared.web.Resources;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ApiVersionResource.class)
@WebSecurityTestContext
@EnableConfigurationProperties({ApplicationProperties.class})
class ApiVersionResourceTest {
    @Autowired
    private MockMvc mvc;

    @Test
    void version_shouldReturnApiVersion() throws Exception {
        mvc.perform(MockMvcRequestBuilders.get(Resources.API_VERSION))
                .andDo(print())
                .andExpect(status().isOk());
    }

}
