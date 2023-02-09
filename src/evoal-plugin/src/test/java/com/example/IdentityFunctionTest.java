package com.example;

import de.evoal.core.api.properties.Properties;
import de.evoal.core.api.properties.PropertiesSpecification;
import de.evoal.core.api.utils.InitializationException;
import de.evoal.core.junit.dsl.LanguageHelper;
import de.evoal.languages.model.generator.Configuration;
import de.evoal.languages.model.generator.Step;
import de.evoal.languages.model.instance.DataReference;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class IdentityFunctionTest {
    @Test
    public void testEmptyProperties() throws InitializationException {
        // load some configuration file from src/test/resources
        final Configuration configuration = LanguageHelper.loadFromClasspath("identity-simple/identity.generator");

        // fetch step configuration for testee
        final Step step = configuration.getPipelines().get(0).getSteps().get(0);

        // generate specification and test properties
        final PropertiesSpecification specification = PropertiesSpecification.builder()
                .add(step.getReads().stream().map(DataReference::getDefinition))
                .add(step.getWrites().stream().map(DataReference::getDefinition))
                .build();
        final Properties props = new Properties(specification);
        props.put(specification.get(specification.indexOf("x:0")), 3.0);

        final Properties result = new IdentityFunction() // create testee
                .init(step)                              // init testeee
                .apply(props);                           // apply testee to test data
        
        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals(3.0, result.get(specification.indexOf("x:0")));
        Assertions.assertEquals(3.0, result.get(specification.indexOf("x:1")));
    }
}
