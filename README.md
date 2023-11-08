# Plugin Template Description

This is a plugin template for EvoAl plugins to give new developers an
idea of how to start when extending EvoAl. As in the usage, there are
two different *worlds*: the Eclipse world and the EvoAl world. We will
start with explaining the EvoAl world and in the second part, we will
have a look at the Eclipse world.

## EvoAl Plugin Development
To create an EvoAl plugin you simply have to copy the plugin project
and change its name.

### Adapting the template
To rename your plugin, you have to change the group and artifact in the
contained `pom.xml`. Therefore, it is a good idea to choose a Java package
name for your project and derive the group id and artifact name from this
package. Afterward, make sure to have the classes and the resources in the
corresponding folder.

*Example:* Imagine, you chose the package ```de.unibremen.agst.optimisation```.
A good choice for the group name would be `de.unibremen.agst` and `optimisation`
would be a good choice for the artifact name. Therefore, you have to change the
`pom.xml` to the following:

```xml
  <!-- Replace settings to your needs -->
  <groupId>de.unibremen.agst</groupId>
  <artifactId>optimisation</artifactId>
  <version>1.0-SNAPSHOT</version>
  <name>My own EvoAl plugin</name>
```

Consequently, you have to implement your classes somewhere in the package
`de.unibremen.agst.optimisation`, e.g., `de.unibremen.agst.optimisation.IdentityFunction`. Next, you have to do the same for EvoAl definition
files, e.g., you have to move `com/example/generator.dl` to `de/unibremen/agst/optimisation/generator.dl`. Please do not forget to adapt the module name in the
file to `de.unibremen.agst.optimisation.generator`.

Lastly, and also very important, you have to adapt the `module-info.java` of the
project:

```java
module de.unibremen.agst.optimisation {
    // declare dependencies to evoal
    requires de.evoal.core.main;
    requires de.evoal.generator.main;

    // CDI related dependencies
    requires jakarta.inject.api;
    requires jakarta.enterprise.cdi.api;

    // logging
    requires org.slf4j;

    // open the package to CDI allowing CDI to create instances using reflection.
    // additionally, we have to open the folder to allow EvoAl to access the .dl file
    opens de.unibremen.agst.optimisation to weld.core.impl;
}
```
### How to build

To build your plugin, you have to execute the following command:
```shell
mvn package
```
Since the template project *inherits* from ```de.evoal:core.plugin```, everything is
prepared for a proper plugin build. Afterward, you have to copy the resulting folder
```target/<ARTIFACT_ID>``` to your EvoAl release (simply put it into the ```plugins``` 
folder). Alternatively, you can simply use a symbolic link. This way, you do not have
to copy the plugin after each rebuild. Depending on your configuration, EvoAl will use
your added plugin.

## Using your plugin in Eclipse
It is planned that language extensions can read the specifications from an EvoAl 
release. Pitifully, we haven't implemented this magic so far. Therefore, you have
to add the definitions to the Eclipse workspace. The suggested way is to create a
new project and add two folders to this project. The first one is called
`definitions` and you can make it a symbolic link to the `definitions` folder of
your EvoAl release. You can do this by clicking the button `Advanced >>`. The
second folder is the `plugin-definitions` folder and links to the `src/main/resources`
folder of your plugin. This way Eclipse is capable of finding all definitions when
you write DSL files for testing.