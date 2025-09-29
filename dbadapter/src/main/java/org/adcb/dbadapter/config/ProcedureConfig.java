package org.adcb.dbadapter.config;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import java.util.HashMap;
import java.util.Map;

@Configuration
@PropertySource(
        value = "classpath:stored-procedures.yml",
        factory = YamlPropertySourceFactory.class
)
@ConfigurationProperties(prefix = "procedures")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProcedureConfig {

    private Map<String, org.adcb.jpacore.model.ProcedureDefinition> procedures = new HashMap<>();

    public org.adcb.jpacore.model.ProcedureDefinition get(String key) {
        return procedures.get(key);
    }
}
