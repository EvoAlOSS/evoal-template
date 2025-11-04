package com.example;

import de.evoal.core.api.ecore.Space;
import de.evoal.core.api.ecore.TypedEObject;
import de.evoal.core.api.properties.Properties;
import de.evoal.core.api.properties.PropertySpecification;
import de.evoal.core.interpreter.api.InterpreterState;
import de.evoal.pipeline.api.model.PipelineComponent;
import de.evoal.pipeline.api.model.PipelineComponentImpl;
import lombok.NonNull;
import org.eclipse.emf.ecore.EStructuralFeature;
//import de.evoal.generator.api.AbstractGeneratorFunction;

import javax.enterprise.context.Dependent;
import javax.inject.Named;

/**
 * Exemplary identity function that extends the abstract generator.
 *
 * The {@see Named} annotation has to match the name in the <pre>generator.dl</pre>.
 */
@Dependent
@Named("com.example.generator.identity")
public class IdentityFunction extends PipelineComponentImpl {
    @Override
    public @NonNull TypedEObject apply(@NonNull TypedEObject object) {
        final EStructuralFeature source = getReads().iterator().next();
        for(final EStructuralFeature target : getWrites()) {
            // this is a noop
            object.eSet(target, object.eGet(source));
        }

        return object;
    }
}
