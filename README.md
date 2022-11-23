# Plugin Template Description

This is a plugin template for EvoAl plugins.

## How to build
Since the template project *inherits* from ```de.evoal:core.plugin```, everything is prepared for a proper plugin build. Simply execute maven default command:
```shell
$ mvn package
```

## How to execute
After building, you can simply copy the folder ```target/<ARTIFACT_ID>``` to your EvoAl release (simply put into the ```plugins``` folder).
