package com.example;

import de.evoal.core.api.dynamic.EClassProvider;
import de.evoal.core.api.ecore.Space;
import de.evoal.core.api.ecore.TypedEObject;
import de.evoal.core.api.ecore.misc.SpaceHelper;
import de.evoal.core.api.utils.InitializationException;
import de.evoal.core.junit.dsl.LanguageHelper;
import de.evoal.languages.model.generator.ConcreteStep;
import de.evoal.languages.model.generator.GeneratorModule;
import de.evoal.languages.model.generator.Step;
import de.evoal.pipeline.api.model.PipelineComponent;
import de.evoal.pipeline.api.model.PipelineComponentImpl;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Collections;

public class IdentityFunctionTest {
SpaceHelper spaceHelper = new SpaceHelper();
    @Test
    public void testEmptyProperties() throws InitializationException {
        // load some configuration file from src/test/resources
        final GeneratorModule configuration = LanguageHelper.loadFromClasspath("identity-simple/identity.generator");

        // we have to create a dynamic EClass for the pipeline
        final EClassProvider provider = new EClassProvider();
        final EClass pipelineEClass = provider.eClassFor(configuration);
        final Space pipelineSpace = new Space(pipelineEClass);

        // fetch step configuration for testee
        final ConcreteStep step = (ConcreteStep) configuration.getPipelines()
                .get(0)
                .getSteps()
                .get(0);

        System.err.println(pipelineSpace);
        final EStructuralFeature x0 = pipelineSpace.stream()
                .filter(x -> "x:0".equals(x.getName()))
                .findFirst()
                .get();

        final EStructuralFeature x1 = pipelineSpace.stream()
                .filter(x -> "x:1".equals(x.getName()))
                .findFirst()
                .get();


        // generate specification and test properties
        final TypedEObject object = new TypedEObject(pipelineEClass);
        object.eSet(x0, 3.0);

         final PipelineComponentImpl function = new IdentityFunction() // create testee
                .init(step.getInstance());                         // init testeee
         function.setFeatures(pipelineSpace,
                              pipelineSpace.subSpace(Collections.singletonList(x0)),
                              pipelineSpace.subSpace(Collections.singletonList(x1)));

        final TypedEObject result = function.apply(object);                            // apply testee to test data

        Assertions.assertEquals(3.0, result.eGetAsDouble(x0));
        Assertions.assertEquals(3.0, result.eGetAsDouble(x1));
    }
}
