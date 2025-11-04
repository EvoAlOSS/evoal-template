module com.example.extension {
    // declare dependencies to evoal
    requires de.evoal.core.main;
    requires de.evoal.generator.main;

    // CDI related dependencies
    requires jakarta.inject.api;
    requires jakarta.enterprise.cdi.api;

    // logging
    requires org.slf4j;
    requires static lombok;
    requires de.evoal.core.interpreter;
    requires org.eclipse.emf.ecore;

    // open the package to CDI allowing CDI to create instances using reflection.
    // additionally, we have to open the folder to allow EvoAl to access the .dl file
    opens com.example to weld.core.impl;
}