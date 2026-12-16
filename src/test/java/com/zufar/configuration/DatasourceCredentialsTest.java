package com.zufar.configuration;

import org.junit.Test;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.core.env.SystemEnvironmentPropertySource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mock.env.MockEnvironment;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class DatasourceCredentialsTest {
    private MockEnvironment configuration() throws IOException {
        MockEnvironment environment = new MockEnvironment();
        new YamlPropertySourceLoader().load("application", new ClassPathResource("application.yaml"))
                .forEach(source -> environment.getPropertySources().addLast(source));
        return environment;
    }

    @Test
    public void requiresExternalCredentials() throws IOException {
        MockEnvironment environment = configuration();
        for (String property : new String[]{"spring.datasource.username", "spring.datasource.password"}) {
            try {
                environment.getRequiredProperty(property);
                fail("Datasource credentials must require external configuration");
            } catch (IllegalArgumentException expected) {
                // Missing credentials must not resolve to a checked-in fallback.
            }
        }
        Map<String, Object> partial = new HashMap<>();
        partial.put("SPRING_DATASOURCE_USERNAME", UUID.randomUUID().toString());
        environment.getPropertySources().addFirst(new SystemEnvironmentPropertySource("partial", partial));
        try {
            environment.getRequiredProperty("spring.datasource.password");
            fail("A username alone must not supply a fallback password");
        } catch (IllegalArgumentException expected) {
            // Partial configuration must still require a password.
        }
    }

    @Test
    public void resolvesCredentialsFromEnvironment() throws IOException {
        MockEnvironment environment = configuration();
        Map<String, Object> variables = new HashMap<>();
        variables.put("SPRING_DATASOURCE_USERNAME", UUID.randomUUID().toString());
        variables.put("SPRING_DATASOURCE_PASSWORD", UUID.randomUUID().toString());
        environment.getPropertySources().addFirst(new SystemEnvironmentPropertySource("external", variables));
        assertTrue(variables.get("SPRING_DATASOURCE_USERNAME").equals(
                environment.getRequiredProperty("spring.datasource.username")));
        assertTrue(variables.get("SPRING_DATASOURCE_PASSWORD").equals(
                environment.getRequiredProperty("spring.datasource.password")));
    }
}
