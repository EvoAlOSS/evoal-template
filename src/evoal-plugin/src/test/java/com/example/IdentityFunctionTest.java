package com.example;

import de.evoal.core.api.properties.Properties;
import de.evoal.core.api.properties.PropertiesSpecification;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class IdentityFunctionTest {
    @Test
    public void testEmptyProperties() {
        final IdentityFunction testee = new IdentityFunction();
        final PropertiesSpecification specification = PropertiesSpecification.builder().build();
        final Properties props = new Properties(specification);

        final Properties result = testee.apply(props);

        Assertions.assertEquals(0, result.size());
    }
}
