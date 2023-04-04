# Beispiel einer Suche

Die hier enthaltene Konfiguration sucht nach dem Minimum der Ackley-Funktion. Die EvoAl-Installation liegt unter ```${EVOAL}```.

## Enthaltene Dateien
* **definitions/** enthält alle Definitionsdateien von EvoAl. Diese werden mit der Zeit in die plugin-Archive wandern, wenn alle Sprachfeatures implementiert sind. Bis dahin liegen sie noch extern.
* **ackley.ddl** Datendefinition für unseren Test. Definiert einen zweidimensionalen Suchraumen und einen eindimensionalen Optimierungsraum.
* **ea-with-ackley.ol** Einfache Konfiguration eines Evolutionären Algorithmus zur Suche des Minimums.

## Ausführung
Zum Ausführen des folgenden Befehls müssen Sie sich im Order dieser Readme-Datei sein.
```shell
bash ${EVOAL}/bin/run-search.sh . ea-with-ackley.ol output
```

## Ausgabe
Das Ausführen erzeugt einen Order ```output/ea_with-ackley```, in dem eine csv-Datei enthalten ist, die für jede Generation as Beste Individuum enthält.