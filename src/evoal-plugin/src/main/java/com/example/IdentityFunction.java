package com.example;

import lombok.NonNull;

import jakarta.enterprise.context.Dependent;
import jakarta.inject.Named;

import org.eclipse.emf.ecore.EStructuralFeature;

import de.evoal.core.api.ecore.TypedEObject;
import de.evoal.pipeline.api.model.PipelineComponentImpl;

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
