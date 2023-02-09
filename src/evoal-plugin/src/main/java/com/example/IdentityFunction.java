package com.example;

import de.evoal.core.api.properties.Properties;
import de.evoal.core.api.properties.PropertySpecification;
import de.evoal.generator.api.AbstractGeneratorFunction;

import javax.enterprise.context.Dependent;
import javax.inject.Named;

/**
 * Exemplary identity function that extends the abstract generator.
 *
 * The {@see Named} annotation has to match the name in the <pre>generator.dl</pre>.
 */
@Dependent
@Named("identity")
public class IdentityFunction extends AbstractGeneratorFunction {
    @Override
    public Properties apply(final Properties properties) {
        final Properties result = mergeAndCopy(properties);
        final PropertySpecification rSpec = readSpecification.get(0);

        for(final PropertySpecification wSpec : writeSpecification.getProperties()) {
            final Object value = properties.get(rSpec);
            result.put(wSpec, value);
        }

        return result;
    }
}
